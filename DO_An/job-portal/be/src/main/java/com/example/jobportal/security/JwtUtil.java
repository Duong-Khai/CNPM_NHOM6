package com.example.jobportal.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {
  private final SecretKey key;
  private final long expiryMs;

  public JwtUtil(
      @Value("${application.jwt.secret}") String secret,
      @Value("${application.jwt.expiryMinutes:120}") long minutes
  ) {
    this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    this.expiryMs = minutes * 60_000L;
  }

  public String generate(String subject) {
    long now = System.currentTimeMillis();
    return Jwts.builder()
        .subject(subject)
        .issuedAt(new Date(now))
        .expiration(new Date(now + expiryMs))
        .signWith(key, Jwts.SIG.HS256) 
        .compact();
  }

  public String getSubject(String token) {
    return Jwts.parser()
        .verifyWith(key)   
        .build()
        .parseSignedClaims(token)
        .getPayload()
        .getSubject();
  }
}

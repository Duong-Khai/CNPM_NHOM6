package com.example.jobportal.web;

import com.example.jobportal.dto.RegisterReq;
import com.example.jobportal.dto.LoginReq;
import com.example.jobportal.dto.AuthRes;
import com.example.jobportal.entity.User;
import com.example.jobportal.repo.UserRepo;
import com.example.jobportal.security.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
  private final UserRepo users;
  private final BCryptPasswordEncoder encoder;
  private final JwtUtil jwt;

  public AuthController(UserRepo users, BCryptPasswordEncoder encoder, JwtUtil jwt) {
    this.users = users; this.encoder = encoder; this.jwt = jwt;
  }

  @PostMapping("/register")
  public ResponseEntity<?> register(@RequestBody @Valid RegisterReq req) {
    if (users.existsByEmail(req.email())) {
      return ResponseEntity.badRequest().body("Email đã tồn tại");
    }
    var u = User.builder()
        .fullName(req.fullName())
        .email(req.email())
        .password(encoder.encode(req.password()))
        .role(req.role())
        .build();
    users.save(u);
    return ResponseEntity.ok().build();
  }

  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody @Valid LoginReq req) {
    var u = users.findByEmail(req.email()).orElse(null);
    if (u == null) return ResponseEntity.badRequest().body("Sai email/mật khẩu");
    if (!encoder.matches(req.password(), u.getPassword()))
      return ResponseEntity.badRequest().body("Sai email/mật khẩu");

    String token = jwt.generate(u.getEmail()); 
    return ResponseEntity.ok(new AuthRes(token, u.getId(), u.getFullName(), u.getEmail(), u.getRole()));
  }
}

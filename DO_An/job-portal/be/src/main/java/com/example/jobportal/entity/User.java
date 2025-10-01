package com.example.jobportal.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "users", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false) private String fullName;
  @Column(nullable = false) private String email;     
  @Column(nullable = false) private String password;  

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private Role role;  

  private Instant createdAt;

  @PrePersist
  void prePersist() { this.createdAt = Instant.now(); }

  public enum Role { CANDIDATE, EMPLOYER }
}

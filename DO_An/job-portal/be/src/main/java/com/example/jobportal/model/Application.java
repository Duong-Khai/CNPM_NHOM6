package com.example.jobportal.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "applications")
@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
public class Application {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private Long jobId;

  @Column(nullable = false)
  private Long candidateId;

  @Column(length = 4000)
  private String coverLetter;          

  @Column(length = 1000)
  private String cvUrl;                

  @Column(nullable = false)
  private Instant createdAt;
}

package com.example.jobportal.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity @Table(name = "jobs")
@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
public class Job {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false) private String title;
  @Column(nullable = false) private String company;
  @Column(nullable = false) private String location;
  @Column(nullable = false, name="job_type") private String jobType;


  @Column(nullable = false) private Long salary;

  @Column(nullable = false, name="employer_id")
  private Long employerId;

  @Column(nullable = false, name="created_at")
  private Instant createdAt;

  @Column(columnDefinition = "LONGTEXT")   
  private String description;
}

package com.example.jobportal.dto;

import java.time.Instant;

public record ApplicationResp(
  Long id,
  Long jobId,
  Long candidateId,
  String candidateName,
  String candidateEmail,
  String coverLetter,
  String cvUrl,
  Instant createdAt
) {}

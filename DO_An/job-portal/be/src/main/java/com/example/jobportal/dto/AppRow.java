package com.example.jobportal.dto;

import java.time.Instant;

public record AppRow(
    Long id,
    String fullName,
    String email,
    String cvUrl,
    String coverLetter,
    Instant createdAt
) {}

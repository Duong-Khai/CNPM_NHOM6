package com.example.jobportal.dto;

import jakarta.validation.constraints.*;

public record CreateJobReq(
  @NotBlank String title,
  @NotBlank String company,
  @NotBlank String location,
  @NotBlank String jobType,
  @NotBlank String description,
  @NotNull @Min(0) Long salary
) {}

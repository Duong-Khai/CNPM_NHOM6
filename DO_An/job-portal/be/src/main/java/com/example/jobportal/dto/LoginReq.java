package com.example.jobportal.dto;

import jakarta.validation.constraints.*;

public record LoginReq(
  @Email @NotBlank String email,
  @NotBlank String password
) {}

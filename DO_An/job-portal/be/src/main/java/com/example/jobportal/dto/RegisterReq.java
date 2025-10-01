package com.example.jobportal.dto;

import com.example.jobportal.entity.User.Role;
import jakarta.validation.constraints.*;

public record RegisterReq(
  @NotBlank String fullName,
  @Email @NotBlank String email,
  @Size(min = 6) String password,
  @NotNull Role role
) {}

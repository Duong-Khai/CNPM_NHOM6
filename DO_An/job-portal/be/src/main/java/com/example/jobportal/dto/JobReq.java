package com.example.jobportal.dto;

import jakarta.validation.constraints.*;

public record JobReq(
    @NotBlank String title,
    @NotBlank String company,
    @NotBlank String location,
    @NotBlank String jobType,
    @NotBlank String description,
    @Positive @Min(0) Long salary    
) {}


package com.example.jobportal.dto;

import com.example.jobportal.entity.User.Role;

public record LoginRes(
  Long userId,
  String fullName,
  String email,
  Role role
) {}

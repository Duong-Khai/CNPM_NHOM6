package com.example.jobportal.repo;

import com.example.jobportal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {
  Optional<User> findByEmail(String email);
  boolean existsByEmail(String email);

  long countByRole(User.Role role);
  List<User> findByRoleOrderByCreatedAtDesc(User.Role role);
}

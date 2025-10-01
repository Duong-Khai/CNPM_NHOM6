package com.example.jobportal.repo;

import com.example.jobportal.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepo extends JpaRepository<Job, Long> {}

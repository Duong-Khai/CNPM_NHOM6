package com.example.jobportal.web;

import com.example.jobportal.dto.ApplyJobReq;
import com.example.jobportal.dto.AppRow;
import com.example.jobportal.dto.CreateJobReq;
import com.example.jobportal.entity.User;          
import com.example.jobportal.model.Job;           
import com.example.jobportal.model.Application;   
import com.example.jobportal.repo.ApplicationRepo;
import com.example.jobportal.repo.JobRepo;
import com.example.jobportal.repo.UserRepo;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class JobController {

  private final JobRepo jobs;
  private final UserRepo users;
  private final ApplicationRepo applications;

  public JobController(JobRepo jobs, UserRepo users, ApplicationRepo applications) {
    this.jobs = jobs;
    this.users = users;
    this.applications = applications;
  }

  // danh sách công việc
  @GetMapping
  public List<Job> list() {
    return jobs.findAll();
  }

  // lấy id công việc
  @GetMapping("/{id}")
  public Job get(@PathVariable Long id) {
    return jobs.findById(id).orElseThrow();
  }

  // tạo công việc
  @PostMapping
  @PreAuthorize("hasRole('EMPLOYER')")
  public Job create(@Valid @RequestBody CreateJobReq req, Authentication auth) {
    String email = auth.getName();
    User u = users.findByEmail(email).orElseThrow();

    Job j = Job.builder()
        .title(req.title())
        .company(req.company())
        .location(req.location())
        .jobType(req.jobType())
        .description(req.description())
        .salary(req.salary())
        .employerId(u.getId())
        .createdAt(Instant.now())
        .build();

    return jobs.save(j);
  }

  // ứng tuyển
  @PostMapping("/{id}/apply")
  @PreAuthorize("hasRole('CANDIDATE')")
  public Application apply(@PathVariable Long id,
                           @RequestBody ApplyJobReq req,
                           Authentication auth) {
    String email = auth.getName();
    User cand = users.findByEmail(email).orElseThrow();
    Job job = jobs.findById(id).orElseThrow();

    if (applications.existsByJobIdAndCandidateId(job.getId(), cand.getId())) {
      throw new IllegalArgumentException("Bạn đã ứng tuyển công việc này.");
    }

    Application a = Application.builder()
        .jobId(job.getId())
        .candidateId(cand.getId())  
        .coverLetter(req.coverLetter())
        .cvUrl(req.cvUrl())
        .createdAt(Instant.now())
        .build();

    return applications.save(a);
  }

  // ứng viên gửi ứng tuyển
  @GetMapping("/{id}/applications")
  @PreAuthorize("hasRole('EMPLOYER')")
  public List<AppRow> listApplications(@PathVariable Long id, Authentication auth) {
    var email = auth.getName();
    var me = users.findByEmail(email).orElseThrow();
    var job = jobs.findById(id).orElseThrow();

    if (!job.getEmployerId().equals(me.getId())) {
      throw new org.springframework.security.access.AccessDeniedException("Not owner");
    }
    return applications.findRowsByJobId(id);
  }
}

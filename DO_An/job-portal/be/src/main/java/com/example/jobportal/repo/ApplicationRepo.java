package com.example.jobportal.repo;

import com.example.jobportal.dto.AppRow;
import com.example.jobportal.model.Application;   
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ApplicationRepo extends JpaRepository<Application, Long> {

  @Query("""
    select new com.example.jobportal.dto.AppRow(
      a.id, u.fullName, u.email, a.cvUrl, a.coverLetter, a.createdAt
    )
    from Application a
    join User u on u.id = a.candidateId
    where a.jobId = :jobId
    order by a.createdAt desc
  """)
  List<AppRow> findRowsByJobId(@Param("jobId") Long jobId);

  boolean existsByJobIdAndCandidateId(Long jobId, Long candidateId);
}

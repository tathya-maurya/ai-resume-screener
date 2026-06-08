package com.resumescreener.ai_resume_screener.repository;

import com.resumescreener.ai_resume_screener.entity.JobDescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobDescriptionRepository extends JpaRepository<JobDescription, Long> {
    List<JobDescription> findByUserId(Long userId);
    List<JobDescription> findByUserIdOrderByCreatedAtDesc(Long userId);
}


package com.resumescreener.ai_resume_screener.repository;

import com.resumescreener.ai_resume_screener.entity.ScreeningResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScreeningResultRepository extends JpaRepository<ScreeningResult, Long> {
    List<ScreeningResult> findByResumeId(Long resumeId);
    List<ScreeningResult> findByJobDescriptionId(Long jobDescriptionId);
    List<ScreeningResult> findByResumeIdOrderByScreenedAtDesc(Long resumeId);
    List<ScreeningResult> findByJobDescriptionIdOrderByMatchScoreDesc(Long jobDescriptionId);
}


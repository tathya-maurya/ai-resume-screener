package com.resumescreener.ai_resume_screener.repository;

import com.resumescreener.ai_resume_screener.entity.ScreeningHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScreeningHistoryRepository extends JpaRepository<ScreeningHistory, Long> {
    List<ScreeningHistory> findByResumeIdOrderByCreatedAtAsc(Long resumeId);
    List<ScreeningHistory> findByScreeningResultId(Long screeningResultId);
}


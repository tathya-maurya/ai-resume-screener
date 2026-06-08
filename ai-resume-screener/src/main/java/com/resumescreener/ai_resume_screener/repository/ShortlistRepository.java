package com.resumescreener.ai_resume_screener.repository;

import com.resumescreener.ai_resume_screener.entity.Shortlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShortlistRepository extends JpaRepository<Shortlist, Long> {
    List<Shortlist> findByUserId(Long userId);
    List<Shortlist> findByUserIdAndDecision(Long userId, Shortlist.Decision decision);
    Optional<Shortlist> findByScreeningResultId(Long screeningResultId);
    List<Shortlist> findByUserIdOrderByCreatedAtDesc(Long userId);
}


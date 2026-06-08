package com.resumescreener.ai_resume_screener.service;

import com.resumescreener.ai_resume_screener.dto.request.ShortlistRequest;
import com.resumescreener.ai_resume_screener.dto.response.ShortlistResponse;
import com.resumescreener.ai_resume_screener.entity.*;
import com.resumescreener.ai_resume_screener.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ShortlistService {

    private final ShortlistRepository shortlistRepository;
    private final UserRepository userRepository;
    private final ScreeningResultRepository screeningResultRepository;
    private final ResumeRepository resumeRepository;

    public ShortlistResponse addToShortlist(ShortlistRequest request, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ScreeningResult result = screeningResultRepository.findById(request.getScreeningResultId())
                .orElseThrow(() -> new RuntimeException("Screening result not found"));

        Resume resume = resumeRepository.findById(request.getResumeId())
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        // Update if already exists
        Shortlist shortlist = shortlistRepository
                .findByScreeningResultId(request.getScreeningResultId())
                .orElse(new Shortlist());

        shortlist.setUser(user);
        shortlist.setScreeningResult(result);
        shortlist.setResume(resume);
        shortlist.setDecision(Shortlist.Decision.valueOf(request.getDecision().toUpperCase()));
        shortlist.setRecruiterNotes(request.getRecruiterNotes());

        return mapToResponse(shortlistRepository.save(shortlist));
    }

    public List<ShortlistResponse> getShortlistByUser(Long userId) {
        return shortlistRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ShortlistResponse> getShortlistByDecision(Long userId, String decision) {
        return shortlistRepository
                .findByUserIdAndDecision(userId, Shortlist.Decision.valueOf(decision.toUpperCase()))
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public void removeFromShortlist(Long shortlistId) {
        shortlistRepository.deleteById(shortlistId);
    }

    private ShortlistResponse mapToResponse(Shortlist s) {
        return ShortlistResponse.builder()
                .id(s.getId())
                .resumeId(s.getResume().getId())
                .candidateName(s.getResume().getCandidateName())
                .screeningResultId(s.getScreeningResult().getId())
                .matchScore(s.getScreeningResult().getMatchScore())
                .verdict(s.getScreeningResult().getVerdict().name())
                .decision(s.getDecision().name())
                .recruiterNotes(s.getRecruiterNotes())
                .createdAt(s.getCreatedAt())
                .updatedAt(s.getUpdatedAt())
                .build();
    }
}

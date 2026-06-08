package com.resumescreener.ai_resume_screener.service;

import com.resumescreener.ai_resume_screener.dto.request.ScreeningRequest;
import com.resumescreener.ai_resume_screener.dto.response.ScreeningHistoryResponse;
import com.resumescreener.ai_resume_screener.dto.response.ScreeningResultResponse;
import com.resumescreener.ai_resume_screener.entity.*;
import com.resumescreener.ai_resume_screener.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ScreeningService {

    private final ResumeService resumeService;
    private final JobDescriptionService jobDescriptionService;
    private final AIScreeningService aiScreeningService;
    private final ScreeningResultRepository screeningResultRepository;
    private final ScreeningHistoryRepository screeningHistoryRepository;

    @Transactional
    public List<ScreeningResultResponse> screenResume(ScreeningRequest request) {
        Resume resume = resumeService.getResumeById(request.getResumeId());
        List<ScreeningResultResponse> results = new ArrayList<>();

        for (Long jdId : request.getJobDescriptionIds()) {
            JobDescription jd = jobDescriptionService.getJDEntityById(jdId);

            // Call AI
            Map<String, Object> aiResult = aiScreeningService.analyzeResume(
                    resume.getExtractedText(),
                    jd.getJdText(),
                    jd.getJobTitle(),
                    jd.getCompanyName()
            );

            // Save result
            ScreeningResult result = buildScreeningResult(resume, jd, aiResult);
            ScreeningResult saved = screeningResultRepository.save(result);

            // Save history entry
            saveHistory(resume, saved);

            results.add(mapToResponse(saved));
        }

        return results;
    }

    public List<ScreeningResultResponse> getResultsByResume(Long resumeId) {
        return screeningResultRepository.findByResumeIdOrderByScreenedAtDesc(resumeId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ScreeningResultResponse> getResultsByJD(Long jdId) {
        return screeningResultRepository.findByJobDescriptionIdOrderByMatchScoreDesc(jdId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ScreeningHistoryResponse> getHistoryByResume(Long resumeId) {
        return screeningHistoryRepository.findByResumeIdOrderByCreatedAtAsc(resumeId)
                .stream()
                .map(this::mapToHistoryResponse)
                .collect(Collectors.toList());
    }

    private ScreeningResult buildScreeningResult(Resume resume, JobDescription jd,
                                                 Map<String, Object> ai) {
        return ScreeningResult.builder()
                .resume(resume)
                .jobDescription(jd)
                .matchScore(getInt(ai, "matchScore"))
                .verdict(ScreeningResult.Verdict.valueOf(getString(ai, "verdict")))
                .matchedSkills(getString(ai, "matchedSkills"))
                .missingKeywords(getString(ai, "missingKeywords"))
                .gapAnalysis(getString(ai, "gapAnalysis"))
                .improvementSuggestions(getString(ai, "improvementSuggestions"))
                .rewrittenBulletPoints(getString(ai, "rewrittenBulletPoints"))
                .generatedSummary(getString(ai, "generatedSummary"))
                .keywordDensityReport(getString(ai, "keywordDensityReport"))
                .atsCompatibilityScore(getString(ai, "atsCompatibilityScore"))
                .atsIssues(getString(ai, "atsIssues"))
                .seniorityLevelMatch(getString(ai, "seniorityLevelMatch"))
                .skillWeightageReport(getString(ai, "skillWeightageReport"))
                .build();
    }

    private void saveHistory(Resume resume, ScreeningResult result) {
        List<ScreeningHistory> existing =
                screeningHistoryRepository.findByResumeIdOrderByCreatedAtAsc(resume.getId());

        ScreeningHistory history = ScreeningHistory.builder()
                .resume(resume)
                .screeningResult(result)
                .scoreAttempt(result.getMatchScore())
                .attemptNumber(existing.size() + 1)
                .build();

        screeningHistoryRepository.save(history);
    }

    private String getString(Map<String, Object> map, String key) {
        Object val = map.get(key);
        return val != null ? val.toString() : null;
    }

    private Integer getInt(Map<String, Object> map, String key) {
        Object val = map.get(key);
        if (val instanceof Integer) return (Integer) val;
        if (val != null) return Integer.parseInt(val.toString());
        return 0;
    }

    private ScreeningResultResponse mapToResponse(ScreeningResult r) {
        return ScreeningResultResponse.builder()
                .id(r.getId())
                .resumeId(r.getResume().getId())
                .candidateName(r.getResume().getCandidateName())
                .jobDescriptionId(r.getJobDescription().getId())
                .jobTitle(r.getJobDescription().getJobTitle())
                .companyName(r.getJobDescription().getCompanyName())
                .matchScore(r.getMatchScore())
                .verdict(r.getVerdict().name())
                .gapAnalysis(r.getGapAnalysis())
                .improvementSuggestions(r.getImprovementSuggestions())
                .missingKeywords(r.getMissingKeywords())
                .matchedSkills(r.getMatchedSkills())
                .rewrittenBulletPoints(r.getRewrittenBulletPoints())
                .generatedSummary(r.getGeneratedSummary())
                .keywordDensityReport(r.getKeywordDensityReport())
                .atsCompatibilityScore(r.getAtsCompatibilityScore())
                .atsIssues(r.getAtsIssues())
                .seniorityLevelMatch(r.getSeniorityLevelMatch())
                .skillWeightageReport(r.getSkillWeightageReport())
                .screenedAt(r.getScreenedAt())
                .build();
    }

    private ScreeningHistoryResponse mapToHistoryResponse(ScreeningHistory h) {
        return ScreeningHistoryResponse.builder()
                .id(h.getId())
                .resumeId(h.getResume().getId())
                .screeningResultId(h.getScreeningResult().getId())
                .scoreAttempt(h.getScoreAttempt())
                .attemptNumber(h.getAttemptNumber())
                .notes(h.getNotes())
                .createdAt(h.getCreatedAt())
                .build();
    }
}

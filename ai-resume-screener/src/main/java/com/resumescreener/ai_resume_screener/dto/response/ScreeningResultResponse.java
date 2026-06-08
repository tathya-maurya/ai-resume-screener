package com.resumescreener.ai_resume_screener.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScreeningResultResponse {
    private Long id;
    private Long resumeId;
    private String candidateName;
    private Long jobDescriptionId;
    private String jobTitle;
    private String companyName;
    private Integer matchScore;
    private String verdict;
    private String gapAnalysis;
    private String improvementSuggestions;
    private String missingKeywords;
    private String matchedSkills;
    private String rewrittenBulletPoints;
    private String generatedSummary;
    private String keywordDensityReport;
    private String atsCompatibilityScore;
    private String atsIssues;
    private String seniorityLevelMatch;
    private String skillWeightageReport;
    private LocalDateTime screenedAt;
}


package com.resumescreener.ai_resume_screener.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "screening_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScreeningResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resume_id", nullable = false)
    private Resume resume;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_description_id", nullable = false)
    private JobDescription jobDescription;

    @Column(nullable = false)
    private Integer matchScore;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Verdict verdict;

    @Column(columnDefinition = "LONGTEXT")
    private String gapAnalysis;

    @Column(columnDefinition = "LONGTEXT")
    private String improvementSuggestions;

    @Column(columnDefinition = "LONGTEXT")
    private String missingKeywords;

    @Column(columnDefinition = "LONGTEXT")
    private String matchedSkills;

    @Column(columnDefinition = "LONGTEXT")
    private String rewrittenBulletPoints;

    @Column(columnDefinition = "LONGTEXT")
    private String generatedSummary;

    @Column(columnDefinition = "LONGTEXT")
    private String keywordDensityReport;

    private String atsCompatibilityScore;

    @Column(columnDefinition = "TEXT")
    private String atsIssues;

    private String seniorityLevelMatch;

    @Column(columnDefinition = "LONGTEXT")
    private String skillWeightageReport;

    @CreationTimestamp
    private LocalDateTime screenedAt;

    @OneToMany(mappedBy = "screeningResult", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ScreeningHistory> screeningHistories;

    @OneToOne(mappedBy = "screeningResult", cascade = CascadeType.ALL)
    private Shortlist shortlist;

    public enum Verdict {
        FIT, NOT_FIT, MAYBE
    }
}

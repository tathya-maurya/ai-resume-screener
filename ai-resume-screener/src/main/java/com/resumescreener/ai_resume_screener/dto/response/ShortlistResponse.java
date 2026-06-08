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
public class ShortlistResponse {
    private Long id;
    private Long resumeId;
    private String candidateName;
    private Long screeningResultId;
    private Integer matchScore;
    private String verdict;
    private String decision;
    private String recruiterNotes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

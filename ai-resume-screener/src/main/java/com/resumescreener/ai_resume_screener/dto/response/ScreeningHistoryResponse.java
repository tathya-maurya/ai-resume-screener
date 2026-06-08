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
public class ScreeningHistoryResponse {
    private Long id;
    private Long resumeId;
    private Long screeningResultId;
    private Integer scoreAttempt;
    private Integer attemptNumber;
    private String notes;
    private LocalDateTime createdAt;
}


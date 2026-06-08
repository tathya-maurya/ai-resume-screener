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
public class ResumeResponse {
    private Long id;
    private String fileName;
    private String candidateName;
    private String candidateEmail;
    private String candidatePhone;
    private LocalDateTime uploadedAt;
    private Long userId;
}


package com.resumescreener.ai_resume_screener.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class ScreeningRequest {

    @NotNull(message = "Resume ID is required")
    private Long resumeId;

    @NotNull(message = "At least one Job Description ID is required")
    private List<Long> jobDescriptionIds; // supports multiple JD comparison
}

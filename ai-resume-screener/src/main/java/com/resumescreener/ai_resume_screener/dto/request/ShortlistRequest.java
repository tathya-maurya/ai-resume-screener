package com.resumescreener.ai_resume_screener.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ShortlistRequest {

    @NotNull(message = "Screening result ID is required")
    private Long screeningResultId;

    @NotNull(message = "Resume ID is required")
    private Long resumeId;

    @NotBlank(message = "Decision is required")
    private String decision; // ACCEPT, REJECT, MAYBE

    private String recruiterNotes;
}


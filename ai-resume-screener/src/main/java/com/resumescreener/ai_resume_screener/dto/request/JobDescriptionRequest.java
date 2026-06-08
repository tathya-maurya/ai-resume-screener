package com.resumescreener.ai_resume_screener.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class JobDescriptionRequest {

    @NotBlank(message = "Job title is required")
    private String jobTitle;

    @NotBlank(message = "Company name is required")
    private String companyName;

    private String experienceLevel; // INTERN, JUNIOR, MID, SENIOR, LEAD

    @NotBlank(message = "Job description text is required")
    private String jdText;
}


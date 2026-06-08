package com.resumescreener.ai_resume_screener.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class AIScreeningService {

    @Value("${ai.api.key}")
    private String apiKey;

    @Value("${ai.api.url}")
    private String apiUrl;

    @Value("${ai.model}")
    private String model;

    private final ObjectMapper objectMapper;

    public Map<String, Object> analyzeResume(String resumeText, String jdText,
                                             String jobTitle, String companyName) {
        String prompt = buildPrompt(resumeText, jdText, jobTitle, companyName);

        String rawResponse = callClaudeAPI(prompt);
        return parseAIResponse(rawResponse);
    }

    private String buildPrompt(String resumeText, String jdText,
                               String jobTitle, String companyName) {
        return """
                You are an expert ATS (Applicant Tracking System) and senior technical recruiter.
                Analyze the resume against the job description below and respond ONLY in valid JSON format.
                Do not include any text outside the JSON.

                Job Title: %s
                Company: %s

                === JOB DESCRIPTION ===
                %s

                === RESUME ===
                %s

                Respond ONLY with this JSON structure:
                {
                  "matchScore": <integer 0-100>,
                  "verdict": "<FIT | NOT_FIT | MAYBE>",
                  "matchedSkills": ["skill1", "skill2"],
                  "missingKeywords": ["keyword1", "keyword2"],
                  "gapAnalysis": "<detailed analysis of what is missing>",
                  "improvementSuggestions": "<specific actionable suggestions>",
                  "rewrittenBulletPoints": "<2-3 rewritten resume bullet points aligned to JD>",
                  "generatedSummary": "<a tailored resume summary for this JD>",
                  "keywordDensityReport": "<report on keyword usage frequency vs JD>",
                  "atsCompatibilityScore": "<score out of 100>",
                  "atsIssues": "<list of ATS formatting issues found>",
                  "seniorityLevelMatch": "<MATCH | OVERQUALIFIED | UNDERQUALIFIED>",
                  "skillWeightageReport": "<breakdown of critical vs nice-to-have skills match>"
                }
                """.formatted(jobTitle, companyName, jdText, resumeText);
    }

    private String callClaudeAPI(String prompt) {
        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("x-api-key", apiKey);
        headers.set("anthropic-version", "2023-06-01");

        Map<String, Object> requestBody = Map.of(
                "model", model,
                "max_tokens", 2000,
                "messages", List.of(
                        Map.of("role", "user", "content", prompt)
                )
        );

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    apiUrl, HttpMethod.POST, entity, String.class);
            return extractTextFromResponse(response.getBody());
        } catch (Exception e) {
            log.error("AI API call failed: {}", e.getMessage());
            throw new RuntimeException("AI screening failed: " + e.getMessage());
        }
    }

    private String extractTextFromResponse(String responseBody) {
        try {
            JsonNode root = objectMapper.readTree(responseBody);
            return root.path("content").get(0).path("text").asText();
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse AI response: " + e.getMessage());
        }
    }

    private Map<String, Object> parseAIResponse(String rawResponse) {
        try {
            // Strip markdown code fences if present
            String cleaned = rawResponse
                    .replaceAll("```json", "")
                    .replaceAll("```", "")
                    .trim();
            return objectMapper.readValue(cleaned, Map.class);
        } catch (Exception e) {
            log.error("Failed to parse AI JSON response: {}", e.getMessage());
            throw new RuntimeException("Failed to parse AI response as JSON");
        }
    }
}


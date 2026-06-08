package com.resumescreener.ai_resume_screener.controller;

import com.resumescreener.ai_resume_screener.dto.request.ScreeningRequest;
import com.resumescreener.ai_resume_screener.dto.response.ScreeningHistoryResponse;
import com.resumescreener.ai_resume_screener.dto.response.ScreeningResultResponse;
import com.resumescreener.ai_resume_screener.service.ScreeningService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/screening")
@RequiredArgsConstructor
public class ScreeningController {

    private final ScreeningService screeningService;

    // Screen a resume against one or multiple JDs
    @PostMapping
    public ResponseEntity<List<ScreeningResultResponse>> screenResume(
            @Valid @RequestBody ScreeningRequest request) {
        return ResponseEntity.ok(screeningService.screenResume(request));
    }

    // Get all screening results for a resume
    @GetMapping("/resume/{resumeId}")
    public ResponseEntity<List<ScreeningResultResponse>> getResultsByResume(
            @PathVariable Long resumeId) {
        return ResponseEntity.ok(screeningService.getResultsByResume(resumeId));
    }

    // Get all candidates screened for a JD (ranked by score)
    @GetMapping("/jd/{jdId}")
    public ResponseEntity<List<ScreeningResultResponse>> getResultsByJD(
            @PathVariable Long jdId) {
        return ResponseEntity.ok(screeningService.getResultsByJD(jdId));
    }

    // Get screening history (progress tracker)
    @GetMapping("/history/{resumeId}")
    public ResponseEntity<List<ScreeningHistoryResponse>> getHistory(
            @PathVariable Long resumeId) {
        return ResponseEntity.ok(screeningService.getHistoryByResume(resumeId));
    }
}
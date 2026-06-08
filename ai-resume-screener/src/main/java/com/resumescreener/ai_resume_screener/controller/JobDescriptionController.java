package com.resumescreener.ai_resume_screener.controller;

import com.resumescreener.ai_resume_screener.dto.request.JobDescriptionRequest;
import com.resumescreener.ai_resume_screener.dto.response.JobDescriptionResponse;
import com.resumescreener.ai_resume_screener.security.UserDetailsImpl;
import com.resumescreener.ai_resume_screener.service.JobDescriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jd")
@RequiredArgsConstructor
public class JobDescriptionController {

    private final JobDescriptionService jobDescriptionService;

    @PostMapping
    public ResponseEntity<JobDescriptionResponse> createJD(
            @Valid @RequestBody JobDescriptionRequest request,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(
                jobDescriptionService.createJobDescription(request, userDetails.getId())
        );
    }

    @GetMapping
    public ResponseEntity<List<JobDescriptionResponse>> getMyJDs(
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(jobDescriptionService.getJDsByUser(userDetails.getId()));
    }

    @GetMapping("/{jdId}")
    public ResponseEntity<JobDescriptionResponse> getJDById(@PathVariable Long jdId) {
        return ResponseEntity.ok(jobDescriptionService.getJDById(jdId));
    }

    @DeleteMapping("/{jdId}")
    public ResponseEntity<String> deleteJD(@PathVariable Long jdId) {
        jobDescriptionService.deleteJobDescription(jdId);
        return ResponseEntity.ok("Job description deleted successfully");
    }
}
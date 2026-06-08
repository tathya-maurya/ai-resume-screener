package com.resumescreener.ai_resume_screener.controller;

import com.resumescreener.ai_resume_screener.dto.response.ResumeResponse;
import com.resumescreener.ai_resume_screener.security.UserDetailsImpl;
import com.resumescreener.ai_resume_screener.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/resumes")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    @PostMapping("/upload")
    public ResponseEntity<ResumeResponse> uploadResume(
            @RequestParam("file") MultipartFile file,
            @RequestParam("candidateName") String candidateName,
            @RequestParam(value = "candidateEmail", required = false) String candidateEmail,
            @RequestParam(value = "candidatePhone", required = false) String candidatePhone,
            @AuthenticationPrincipal UserDetailsImpl userDetails) throws IOException {

        return ResponseEntity.ok(
                resumeService.uploadResume(file, candidateName,
                        candidateEmail, candidatePhone, userDetails.getId())
        );
    }

    @GetMapping
    public ResponseEntity<List<ResumeResponse>> getMyResumes(
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(resumeService.getResumesByUser(userDetails.getId()));
    }

    @DeleteMapping("/{resumeId}")
    public ResponseEntity<String> deleteResume(
            @PathVariable Long resumeId) {
        resumeService.deleteResume(resumeId);
        return ResponseEntity.ok("Resume deleted successfully");
    }
}

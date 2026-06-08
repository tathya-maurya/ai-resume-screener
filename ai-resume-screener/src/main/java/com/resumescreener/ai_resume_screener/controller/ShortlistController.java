package com.resumescreener.ai_resume_screener.controller;

import com.resumescreener.ai_resume_screener.dto.request.ShortlistRequest;
import com.resumescreener.ai_resume_screener.dto.response.ShortlistResponse;
import com.resumescreener.ai_resume_screener.security.UserDetailsImpl;
import com.resumescreener.ai_resume_screener.service.ShortlistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shortlist")
@RequiredArgsConstructor
public class ShortlistController {

    private final ShortlistService shortlistService;

    // Add or update shortlist decision
    @PostMapping
    public ResponseEntity<ShortlistResponse> addToShortlist(
            @Valid @RequestBody ShortlistRequest request,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(
                shortlistService.addToShortlist(request, userDetails.getId())
        );
    }

    // Get full shortlist for recruiter
    @GetMapping
    public ResponseEntity<List<ShortlistResponse>> getMyShortlist(
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(shortlistService.getShortlistByUser(userDetails.getId()));
    }

    // Filter shortlist by decision
    @GetMapping("/filter")
    public ResponseEntity<List<ShortlistResponse>> filterByDecision(
            @RequestParam String decision,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(
                shortlistService.getShortlistByDecision(userDetails.getId(), decision)
        );
    }

    // Remove from shortlist
    @DeleteMapping("/{shortlistId}")
    public ResponseEntity<String> removeFromShortlist(@PathVariable Long shortlistId) {
        shortlistService.removeFromShortlist(shortlistId);
        return ResponseEntity.ok("Removed from shortlist");
    }
}

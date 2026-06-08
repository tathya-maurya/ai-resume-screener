package com.resumescreener.ai_resume_screener.controller;

import com.resumescreener.ai_resume_screener.dto.request.LoginRequest;
import com.resumescreener.ai_resume_screener.dto.request.RegisterRequest;
import com.resumescreener.ai_resume_screener.dto.response.AuthResponse;
import com.resumescreener.ai_resume_screener.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}


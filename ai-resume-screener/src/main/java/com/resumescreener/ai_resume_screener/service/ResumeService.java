package com.resumescreener.ai_resume_screener.service;

import com.resumescreener.ai_resume_screener.dto.response.ResumeResponse;
import com.resumescreener.ai_resume_screener.entity.Resume;
import com.resumescreener.ai_resume_screener.entity.User;
import com.resumescreener.ai_resume_screener.repository.ResumeRepository;
import com.resumescreener.ai_resume_screener.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ResumeService {

    private final ResumeRepository resumeRepository;
    private final UserRepository userRepository;

    @Value("${app.upload.dir}")
    private String uploadDir;

    public ResumeResponse uploadResume(MultipartFile file, String candidateName,
                                       String candidateEmail, String candidatePhone,
                                       Long userId) throws IOException {
        // Validate file type
        if (!file.getOriginalFilename().endsWith(".pdf")) {
            throw new RuntimeException("Only PDF files are allowed");
        }

        // Save file to disk
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String uniqueFileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(uniqueFileName);
        Files.copy(file.getInputStream(), filePath);

        // Extract text from PDF
        String extractedText = extractTextFromPdf(filePath.toFile());

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resume resume = Resume.builder()
                .user(user)
                .fileName(file.getOriginalFilename())
                .filePath(filePath.toString())
                .extractedText(extractedText)
                .candidateName(candidateName)
                .candidateEmail(candidateEmail)
                .candidatePhone(candidatePhone)
                .build();

        Resume saved = resumeRepository.save(resume);
        return mapToResponse(saved);
    }

    public List<ResumeResponse> getResumesByUser(Long userId) {
        return resumeRepository.findByUserIdOrderByUploadedAtDesc(userId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public Resume getResumeById(Long resumeId) {
        return resumeRepository.findById(resumeId)
                .orElseThrow(() -> new RuntimeException("Resume not found with id: " + resumeId));
    }

    public void deleteResume(Long resumeId) {
        Resume resume = getResumeById(resumeId);
        // Delete file from disk
        try {
            Files.deleteIfExists(Paths.get(resume.getFilePath()));
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete file: " + e.getMessage());
        }
        resumeRepository.deleteById(resumeId);
    }

    private String extractTextFromPdf(File file) throws IOException {
        try (PDDocument document = PDDocument.load(file)) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        }
    }

    private ResumeResponse mapToResponse(Resume resume) {
        return ResumeResponse.builder()
                .id(resume.getId())
                .fileName(resume.getFileName())
                .candidateName(resume.getCandidateName())
                .candidateEmail(resume.getCandidateEmail())
                .candidatePhone(resume.getCandidatePhone())
                .uploadedAt(resume.getUploadedAt())
                .userId(resume.getUser().getId())
                .build();
    }
}


package com.resumescreener.ai_resume_screener.service;

import com.resumescreener.ai_resume_screener.dto.request.JobDescriptionRequest;
import com.resumescreener.ai_resume_screener.dto.response.JobDescriptionResponse;
import com.resumescreener.ai_resume_screener.entity.JobDescription;
import com.resumescreener.ai_resume_screener.entity.User;
import com.resumescreener.ai_resume_screener.repository.JobDescriptionRepository;
import com.resumescreener.ai_resume_screener.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JobDescriptionService {

    private final JobDescriptionRepository jobDescriptionRepository;
    private final UserRepository userRepository;

    public JobDescriptionResponse createJobDescription(JobDescriptionRequest request, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        JobDescription.ExperienceLevel level = request.getExperienceLevel() != null
                ? JobDescription.ExperienceLevel.valueOf(request.getExperienceLevel().toUpperCase())
                : null;

        JobDescription jd = JobDescription.builder()
                .user(user)
                .jobTitle(request.getJobTitle())
                .companyName(request.getCompanyName())
                .experienceLevel(level)
                .jdText(request.getJdText())
                .build();

        JobDescription saved = jobDescriptionRepository.save(jd);
        return mapToResponse(saved);
    }

    public List<JobDescriptionResponse> getJDsByUser(Long userId) {
        return jobDescriptionRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public JobDescriptionResponse getJDById(Long jdId) {
        JobDescription jd = jobDescriptionRepository.findById(jdId)
                .orElseThrow(() -> new RuntimeException("Job Description not found with id: " + jdId));
        return mapToResponse(jd);
    }

    public JobDescription getJDEntityById(Long jdId) {
        return jobDescriptionRepository.findById(jdId)
                .orElseThrow(() -> new RuntimeException("Job Description not found with id: " + jdId));
    }

    public void deleteJobDescription(Long jdId) {
        jobDescriptionRepository.deleteById(jdId);
    }

    private JobDescriptionResponse mapToResponse(JobDescription jd) {
        return JobDescriptionResponse.builder()
                .id(jd.getId())
                .jobTitle(jd.getJobTitle())
                .companyName(jd.getCompanyName())
                .experienceLevel(jd.getExperienceLevel() != null
                        ? jd.getExperienceLevel().name() : null)
                .jdText(jd.getJdText())
                .createdAt(jd.getCreatedAt())
                .userId(jd.getUser().getId())
                .build();
    }
}


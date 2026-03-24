package com.example.Job_Portal_back.Service;

import com.example.Job_Portal_back.Dto.ApplicationRequestDto;
import com.example.Job_Portal_back.Dto.ApplicationResponseDto;
import com.example.Job_Portal_back.Entity.Application;
import com.example.Job_Portal_back.Entity.Job;
import com.example.Job_Portal_back.Entity.User;
import com.example.Job_Portal_back.Repo.ApplicationRepository;
import com.example.Job_Portal_back.Repo.JobRepository;
import com.example.Job_Portal_back.Repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;
    private final JobRepository jobRepository;

    public ApplicationResponseDto applyForJob(String userEmail, ApplicationRequestDto request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Job job = jobRepository.findById(request.getJobId())
                .orElseThrow(() -> new RuntimeException("Job not found"));

        Application application = new Application();
        application.setUser(user);
        application.setJob(job);
        application.setStatus("PENDING");

        Application saved = applicationRepository.save(application);

        return mapToDto(saved);
    }

    public List<ApplicationResponseDto> getUserApplications(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return applicationRepository.findByUser(user)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private ApplicationResponseDto mapToDto(Application application) {
        ApplicationResponseDto dto = new ApplicationResponseDto();
        dto.setId(application.getId());
        dto.setJobTitle(application.getJob().getTitle());
        dto.setJobDescription(application.getJob().getDescription());
        dto.setStatus(application.getStatus());
        dto.setAppliedAt(application.getAppliedAt());
        return dto;
    }
}

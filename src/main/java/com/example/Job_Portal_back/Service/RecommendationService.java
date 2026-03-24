package com.example.Job_Portal_back.Service;

import com.example.Job_Portal_back.Dto.RecommendationDto;
import com.example.Job_Portal_back.Entity.Job;
import com.example.Job_Portal_back.Entity.User;
import com.example.Job_Portal_back.Repo.JobRepository;
import com.example.Job_Portal_back.Repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    private final UserRepository userRepository;
    private final JobRepository jobRepository;

    public List<RecommendationDto> getRecommendations(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<String> userSkills = Arrays.stream(user.getSkills().split(","))
                .map(String::trim)
                .map(String::toLowerCase)
                .toList();

        List<Job> allJobs = jobRepository.findAll();

        List<RecommendationDto> recommendations = new ArrayList<>();

        for (Job job : allJobs) {
            int score = 0;
            String jobDesc = job.getDescription().toLowerCase();
            for (String skill : userSkills) {
                if (jobDesc.contains(skill)) {
                    score++;
                }
            }
            if (score > 0) {
                RecommendationDto dto = new RecommendationDto();
                dto.setJobId(job.getId());
                dto.setTitle(job.getTitle());
                dto.setDescription(job.getDescription());
                dto.setLocation(job.getLocation());
                dto.setMatchScore(score);
                recommendations.add(dto);
            }
        }

        return recommendations.stream()
                .sorted(Comparator.comparingInt(RecommendationDto::getMatchScore).reversed())
                .collect(Collectors.toList());
    }
}
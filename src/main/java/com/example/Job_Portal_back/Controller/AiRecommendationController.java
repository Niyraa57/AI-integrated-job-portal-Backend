package com.example.Job_Portal_back.Controller;

import com.example.Job_Portal_back.Entity.Job;
import com.example.Job_Portal_back.Service.AiRecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ai-recommendations")
@RequiredArgsConstructor
public class AiRecommendationController {

    private final AiRecommendationService aiRecommendationService;

    @GetMapping
    public List<Job> getRecommendations(@AuthenticationPrincipal String email) {
        return aiRecommendationService.getAiRecommendations(email);
    }
}

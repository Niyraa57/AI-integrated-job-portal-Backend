package com.example.Job_Portal_back.Controller;

import com.example.Job_Portal_back.Dto.RecommendationDto;
import com.example.Job_Portal_back.Service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recommendations")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService recommendationService;

    @GetMapping
    public List<RecommendationDto> getRecommendations(@AuthenticationPrincipal String email) {
        return recommendationService.getRecommendations(email);
    }
}
package com.example.Job_Portal_back.Dto;

import lombok.Data;

@Data
public class RecommendationDto {
    private Long jobId;
    private String title;
    private String description;
    private String location;
    private int matchScore; // number of matching skills
}
package com.example.Job_Portal_back.Dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ApplicationResponseDto {
    private Long id;
    private String jobTitle;
    private String jobDescription;
    private String status;
    private LocalDateTime appliedAt;
}
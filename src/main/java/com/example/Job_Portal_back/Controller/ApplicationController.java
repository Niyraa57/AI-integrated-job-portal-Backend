package com.example.Job_Portal_back.Controller;

import com.example.Job_Portal_back.Dto.ApplicationRequestDto;
import com.example.Job_Portal_back.Dto.ApplicationResponseDto;
import com.example.Job_Portal_back.Service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    @PostMapping
    public ApplicationResponseDto applyForJob(
            @RequestBody ApplicationRequestDto request,
            @AuthenticationPrincipal String email) {
        return applicationService.applyForJob(email, request);
    }

    @GetMapping
    public List<ApplicationResponseDto> getUserApplications(
            @AuthenticationPrincipal String email) {
        return applicationService.getUserApplications(email);
    }
}

package com.example.Job_Portal_back.Controller;

import com.example.Job_Portal_back.Entity.Job;
import com.example.Job_Portal_back.Service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;

    @GetMapping
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    @PostMapping
    public Job createJob(@RequestBody Job job, @AuthenticationPrincipal String email) {
        return jobService.createJob(job);
    }

}
package com.example.Job_Portal_back.Service;


import com.example.Job_Portal_back.Entity.Job;
import com.example.Job_Portal_back.Repo.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job createJob(Job job) {
        return jobRepository.save(job);

    }
}
package com.example.Job_Portal_back.Repo;

import com.example.Job_Portal_back.Entity.Job;
import com.example.Job_Portal_back.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Job_Portal_back.Entity.Application;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByUser(User user);

    List<Application> findByJob(Job job);
}
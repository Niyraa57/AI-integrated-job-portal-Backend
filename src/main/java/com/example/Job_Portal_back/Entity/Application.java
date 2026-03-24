package com.example.Job_Portal_back.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "application")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many applications can be from one user
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Many applications can be for one job
    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;

    private String status = "PENDING"; // default status

    private LocalDateTime appliedAt = LocalDateTime.now();
}
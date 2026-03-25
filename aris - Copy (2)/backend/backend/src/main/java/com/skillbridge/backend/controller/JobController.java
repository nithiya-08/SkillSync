package com.skillbridge.backend.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import java.util.*;

import com.skillbridge.backend.model.Job;
import com.skillbridge.backend.repository.JobRepository;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    @PostMapping("/")
    public ResponseEntity<?> addJob(@RequestBody Job job) {
        try {
            Job savedJob = jobRepository.save(job);
            return ResponseEntity.ok(savedJob);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Failed to add job: " + e.getMessage()));
        }
    }

    @GetMapping("/match/{workerId}")
    public ResponseEntity<?> getMatchedJobs(@PathVariable int workerId) {
        try {
            List<Job> jobs = jobRepository.findMatchedJobsForWorker(workerId);
            return ResponseEntity.ok(jobs);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Failed to get matched jobs: " + e.getMessage()));
        }
    }
}


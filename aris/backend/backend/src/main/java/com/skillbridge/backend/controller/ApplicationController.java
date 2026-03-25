package com.skillbridge.backend.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import java.util.*;

import com.skillbridge.backend.model.Application;
import com.skillbridge.backend.repository.ApplicationRepository;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private ApplicationRepository applicationRepository;

    @PostMapping("/apply")
    public ResponseEntity<?> applyForJob(@RequestBody Application application) {
        try {
            @SuppressWarnings("null")
            Application savedApplication = applicationRepository.save(application);
            return ResponseEntity.ok(savedApplication);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Failed to apply for job: " + e.getMessage()));
        }
    }

    @GetMapping("/worker/{workerId}")
    public ResponseEntity<?> getApplicationsByWorker(@PathVariable int workerId) {
        try {
            List<Application> applications = applicationRepository.findByWorkerId(workerId);
            return ResponseEntity.ok(applications);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Failed to get applications: " + e.getMessage()));
        }
    }
}
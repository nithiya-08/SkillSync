package com.skillbridge.backend.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import java.util.*;

import com.skillbridge.backend.model.Worker;
import com.skillbridge.backend.model.Skill;
import com.skillbridge.backend.model.Job;
import com.skillbridge.backend.repository.WorkerRepository;
import com.skillbridge.backend.repository.SkillRepository;
import com.skillbridge.backend.repository.JobRepository;

@RestController
@RequestMapping("/api/workers")
public class WorkerController {

    @Autowired
    private WorkerRepository workerRepository;

    @Autowired
    private SkillRepository skillRepository;

    @Autowired
    private JobRepository jobRepository;

    @PostMapping("/register")
    public ResponseEntity<?> registerWorker(@RequestBody Worker worker) {
        try {
            @SuppressWarnings("null")
            Worker savedWorker = workerRepository.save(worker);
            // Generate skillPassportId after save to get id
            savedWorker.setSkillPassportId("SKILL_" + (100 + savedWorker.getId()));
            workerRepository.save(savedWorker);
            return ResponseEntity.ok(savedWorker);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Failed to register worker: " + e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getWorkerById(@PathVariable int id) {
        try {
            Optional<Worker> worker = workerRepository.findById(id);
            if (worker.isPresent()) {
                return ResponseEntity.ok(worker.get());
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Failed to get worker: " + e.getMessage()));
        }
    }

    @PostMapping("/add-skill")
    public ResponseEntity<?> addSkill(@RequestBody Skill skill) {
        try {
            @SuppressWarnings("null")
            Skill savedSkill = skillRepository.save(skill);
            return ResponseEntity.ok(Map.of("success", true, "skill", savedSkill));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Failed to add skill: " + e.getMessage()));
        }
    }

    @GetMapping("/jobs")
    public ResponseEntity<?> getJobsBySkill(@RequestParam String skill) {
        try {
            List<Job> jobs = jobRepository.findAll();
            List<Job> matched = new ArrayList<>();
            for (Job job : jobs) {
                if (job.getSkillRequired() != null && job.getSkillRequired().equalsIgnoreCase(skill)) {
                    matched.add(job);
                }
            }
            return ResponseEntity.ok(matched);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Failed to get jobs: " + e.getMessage()));
        }
    }

    @PutMapping("/profile/{id}")
    public ResponseEntity<?> updateWorkerProfile(@PathVariable int id, @RequestBody Map<String, Object> updates) {
        try {
            Optional<Worker> existing = workerRepository.findById(id);
            if (existing.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            Worker worker = existing.get();
            if (updates.containsKey("name")) {
                worker.setName(updates.get("name").toString());
            }
            if (updates.containsKey("phone")) {
                worker.setPhone(updates.get("phone").toString());
            }
            if (updates.containsKey("location")) {
                worker.setLocation(updates.get("location").toString());
            }
            if (updates.containsKey("availability")) {
                worker.setAvailability(updates.get("availability").toString());
            }
            if (updates.containsKey("about")) {
                worker.setAbout(updates.get("about").toString());
            }
            @SuppressWarnings("null")
            Worker saved = workerRepository.save(worker);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Failed to update profile: " + e.getMessage()));
        }
    }
}

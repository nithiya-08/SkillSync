package com.skillbridge.backend.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import java.util.*;

import com.skillbridge.backend.model.Worker;
import com.skillbridge.backend.repository.WorkerRepository;

@RestController
@RequestMapping("/api/workers")
public class WorkerController {

    @Autowired
    private WorkerRepository workerRepository;

    @PostMapping("/register")
    public ResponseEntity<?> registerWorker(@RequestBody Worker worker) {
        try {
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
}

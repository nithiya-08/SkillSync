package com.skillbridge.backend.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import java.util.*;

import com.skillbridge.backend.model.Hirer;
import com.skillbridge.backend.repository.HirerRepository;

@RestController
@RequestMapping("/api/hirers")
public class HirerController {

    @Autowired
    private HirerRepository hirerRepository;

    @PostMapping("/register")
    public ResponseEntity<?> registerHirer(@RequestBody Hirer hirer) {
        try {
            @SuppressWarnings("null")
            Hirer savedHirer = hirerRepository.save(hirer);
            return ResponseEntity.ok(savedHirer);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Failed to register hirer: " + e.getMessage()));
        }
    }
}

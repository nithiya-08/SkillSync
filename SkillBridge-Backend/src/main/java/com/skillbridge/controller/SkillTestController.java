package com.skillbridge.controller;

import com.skillbridge.dto.ApiResponse;
import com.skillbridge.dto.StartTestRequest;
import com.skillbridge.dto.TestStatusResponse;
import com.skillbridge.model.SkillTest;
import com.skillbridge.service.SkillTestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
@CrossOrigin(origins = "*", maxAge = 3600)
public class SkillTestController {
    
    @Autowired
    private SkillTestService skillTestService;
    
    /**
     * GET /api/skills/test-status/{passportId}
     * Retrieves the current test status for a worker's skill
     */
    @GetMapping("/test-status/{passportId}")
    public ResponseEntity<ApiResponse<TestStatusResponse>> getTestStatus(
            @PathVariable String passportId,
            @RequestParam(defaultValue = "Other") String skill) {
        try {
            TestStatusResponse status = skillTestService.getTestStatus(passportId, skill);
            return ResponseEntity.ok(new ApiResponse<>(true, "Test status retrieved successfully", status));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Error retrieving test status: " + e.getMessage(), null, 500));
        }
    }
    
    /**
     * POST /api/skills/test/start
     * Initiates a new skill test attempt
     */
    @PostMapping("/test/start")
    public ResponseEntity<ApiResponse<SkillTest>> startTest(@RequestBody StartTestRequest request) {
        try {
            if (request.getPassportId() == null || request.getPassportId().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new ApiResponse<>(false, "Passport ID is required", null, 400));
            }
            
            String skill = request.getSkill() != null ? request.getSkill() : "Other";
            SkillTest test = skillTestService.startTest(request.getPassportId(), skill);
            
            return ResponseEntity.ok(new ApiResponse<>(true, "Test started successfully", test));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null, 400));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Error starting test: " + e.getMessage(), null, 500));
        }
    }
    
    /**
     * POST /api/skills/test/submit
     * Submits completed test with score
     */
    @PostMapping("/test/submit")
    public ResponseEntity<ApiResponse<SkillTest>> submitTest(
            @RequestParam String passportId,
            @RequestParam String skill,
            @RequestParam Integer score,
            @RequestParam Integer totalQuestions) {
        try {
            if (passportId == null || passportId.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new ApiResponse<>(false, "Passport ID is required", null, 400));
            }
            
            SkillTest result = skillTestService.submitTest(passportId, skill, score, totalQuestions);
            return ResponseEntity.ok(new ApiResponse<>(true, "Test submitted successfully", result));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null, 400));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Error submitting test: " + e.getMessage(), null, 500));
        }
    }
    
    /**
     * GET /api/skills/test-history/{passportId}
     * Retrieves test history for a worker
     */
    @GetMapping("/test-history/{passportId}")
    public ResponseEntity<ApiResponse<List<SkillTest>>> getTestHistory(
            @PathVariable String passportId) {
        try {
            List<SkillTest> history = skillTestService.getTestHistory(passportId);
            return ResponseEntity.ok(new ApiResponse<>(true, "Test history retrieved successfully", history));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Error retrieving test history: " + e.getMessage(), null, 500));
        }
    }
    
    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Skill Test API is running", "OK"));
    }
}

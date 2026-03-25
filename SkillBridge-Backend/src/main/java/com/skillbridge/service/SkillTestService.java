package com.skillbridge.service;

import com.skillbridge.dto.TestStatusResponse;
import com.skillbridge.model.SkillTest;
import com.skillbridge.repository.SkillTestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
public class SkillTestService {
    
    @Autowired
    private SkillTestRepository skillTestRepository;
    
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMM dd, yyyy hh:mm a");
    
    public TestStatusResponse getTestStatus(String passportId, String skill) {
        TestStatusResponse response = new TestStatusResponse();
        
        try {
            Optional<SkillTest> testRecord = skillTestRepository.findByPassportIdAndSkill(passportId, skill);
            
            if (testRecord.isPresent()) {
                SkillTest test = testRecord.get();
                
                response.setStatus(formatStatus(test.getStatus()));
                response.setAttemptsRemaining(String.valueOf(test.getMaxAttempts() - test.getAttemptsUsed()));
                response.setCanTakeTest(test.getAttemptsUsed() < test.getMaxAttempts());
                
                if ("COMPLETED".equals(test.getStatus()) || "PASSED".equals(test.getStatus()) || "FAILED".equals(test.getStatus())) {
                    response.setScore(test.getScore() + "/" + (test.getTotalQuestions() != null ? test.getTotalQuestions() : 100));
                    response.setLastAttempt(test.getEndTime() != null ? test.getEndTime().format(dateFormatter) : "N/A");
                    response.setBadgeLevel(test.getBadgeLevel() != null ? test.getBadgeLevel() : "N/A");
                } else {
                    response.setScore("0/100");
                    response.setLastAttempt("Not taken yet");
                    response.setBadgeLevel("N/A");
                }
            } else {
                // First time taking test - create initial record
                SkillTest newTest = new SkillTest();
                newTest.setPassportId(passportId);
                newTest.setSkill(skill);
                newTest.setStatus("NOT_STARTED");
                newTest.setAttemptsUsed(0);
                skillTestRepository.save(newTest);
                
                response.setStatus("Not Started");
                response.setScore("0/100");
                response.setLastAttempt("Never");
                response.setAttemptsRemaining("3");
                response.setCanTakeTest(true);
                response.setBadgeLevel("N/A");
            }
            
        } catch (Exception e) {
            response.setMessage("Error retrieving test status: " + e.getMessage());
        }
        
        return response;
    }
    
    public SkillTest startTest(String passportId, String skill) {
        Optional<SkillTest> existingTest = skillTestRepository.findByPassportIdAndSkill(passportId, skill);
        
        SkillTest test;
        if (existingTest.isPresent()) {
            test = existingTest.get();
            // Check if can take another attempt
            if (test.getAttemptsUsed() >= test.getMaxAttempts()) {
                throw new RuntimeException("Maximum attempts reached for this skill test");
            }
        } else {
            test = new SkillTest();
            test.setPassportId(passportId);
            test.setSkill(skill);
        }
        
        test.setStatus("IN_PROGRESS");
        test.setStartTime(LocalDateTime.now());
        test.setAttemptsUsed(test.getAttemptsUsed() + 1);
        
        return skillTestRepository.save(test);
    }
    
    public SkillTest submitTest(String passportId, String skill, Integer score, Integer totalQuestions) {
        Optional<SkillTest> existingTest = skillTestRepository.findByPassportIdAndSkill(passportId, skill);
        
        if (!existingTest.isPresent()) {
            throw new RuntimeException("Test record not found");
        }
        
        SkillTest test = existingTest.get();
        test.setEndTime(LocalDateTime.now());
        test.setScore(score);
        test.setTotalQuestions(totalQuestions);
        test.setCorrectAnswers(score);
        test.setDurationMinutes(calculateDuration(test.getStartTime(), LocalDateTime.now()));
        
        // Determine status and badge based on score
        int percentage = (score * 100) / totalQuestions;
        if (percentage >= test.getPassScore()) {
            test.setStatus("PASSED");
            test.setBadgeLevel(determineBadgeLevel(percentage));
        } else {
            test.setStatus("FAILED");
            test.setBadgeLevel("BEGINNER");
        }
        
        return skillTestRepository.save(test);
    }
    
    public List<SkillTest> getTestHistory(String passportId) {
        return skillTestRepository.findByPassportIdOrderByUpdatedAtDesc(passportId);
    }
    
    private String formatStatus(String status) {
        if (status == null) return "Not Started";
        return status.replace("_", " ").substring(0, 1).toUpperCase() + 
               status.replace("_", " ").substring(1).toLowerCase();
    }
    
    private String determineBadgeLevel(int percentage) {
        if (percentage >= 85) {
            return "EXPERT";
        } else if (percentage >= 70) {
            return "INTERMEDIATE";
        } else {
            return "BEGINNER";
        }
    }
    
    private Integer calculateDuration(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null) return 0;
        return (int) (java.time.temporal.ChronoUnit.MINUTES.between(start, end));
    }
}

package com.skillbridge.dto;

public class TestStatusResponse {
    private String status;
    private String lastAttempt;
    private String score;
    private String attemptsRemaining;
    private String badgeLevel;
    private Boolean canTakeTest;
    private String message;
    
    public TestStatusResponse() {}
    
    public TestStatusResponse(String status, String lastAttempt, String score, 
                             String attemptsRemaining, String badgeLevel, Boolean canTakeTest) {
        this.status = status;
        this.lastAttempt = lastAttempt;
        this.score = score;
        this.attemptsRemaining = attemptsRemaining;
        this.badgeLevel = badgeLevel;
        this.canTakeTest = canTakeTest;
    }
    
    // Getters and Setters
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getLastAttempt() { return lastAttempt; }
    public void setLastAttempt(String lastAttempt) { this.lastAttempt = lastAttempt; }
    
    public String getScore() { return score; }
    public void setScore(String score) { this.score = score; }
    
    public String getAttemptsRemaining() { return attemptsRemaining; }
    public void setAttemptsRemaining(String attemptsRemaining) { this.attemptsRemaining = attemptsRemaining; }
    
    public String getBadgeLevel() { return badgeLevel; }
    public void setBadgeLevel(String badgeLevel) { this.badgeLevel = badgeLevel; }
    
    public Boolean getCanTakeTest() { return canTakeTest; }
    public void setCanTakeTest(Boolean canTakeTest) { this.canTakeTest = canTakeTest; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}

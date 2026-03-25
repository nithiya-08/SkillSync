package com.skillbridge.dto;

public class StartTestRequest {
    private String passportId;
    private String skill;
    private String timestamp;
    
    public StartTestRequest() {}
    
    public StartTestRequest(String passportId, String skill, String timestamp) {
        this.passportId = passportId;
        this.skill = skill;
        this.timestamp = timestamp;
    }
    
    // Getters and Setters
    public String getPassportId() { return passportId; }
    public void setPassportId(String passportId) { this.passportId = passportId; }
    
    public String getSkill() { return skill; }
    public void setSkill(String skill) { this.skill = skill; }
    
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}

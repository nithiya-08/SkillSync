package com.skillbridge.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "applications")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int workerId;
    private int jobId;
    private String status;
    
    // Worker details
    private String workerName;
    private String workerEmail;
    private String workerPhone;
    private String workerSkill;
    private String workerSkillLevel;
    private String workerPassportId;
    private String workerBadge;
    private String workerLocation;
    
    // Job details
    private String jobTitle;
    
    // Application metadata
    private String appliedAt;

    public Application() {
    }

    public Application(int workerId, int jobId, String status) {
        this.workerId = workerId;
        this.jobId = jobId;
        this.status = status;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getWorkerId() {
        return workerId;
    }

    public void setWorkerId(int workerId) {
        this.workerId = workerId;
    }

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Worker details getters and setters
    public String getWorkerName() {
        return workerName;
    }

    public void setWorkerName(String workerName) {
        this.workerName = workerName;
    }

    public String getWorkerEmail() {
        return workerEmail;
    }

    public void setWorkerEmail(String workerEmail) {
        this.workerEmail = workerEmail;
    }

    public String getWorkerPhone() {
        return workerPhone;
    }

    public void setWorkerPhone(String workerPhone) {
        this.workerPhone = workerPhone;
    }

    public String getWorkerSkill() {
        return workerSkill;
    }

    public void setWorkerSkill(String workerSkill) {
        this.workerSkill = workerSkill;
    }

    public String getWorkerSkillLevel() {
        return workerSkillLevel;
    }

    public void setWorkerSkillLevel(String workerSkillLevel) {
        this.workerSkillLevel = workerSkillLevel;
    }

    public String getWorkerPassportId() {
        return workerPassportId;
    }

    public void setWorkerPassportId(String workerPassportId) {
        this.workerPassportId = workerPassportId;
    }

    public String getWorkerBadge() {
        return workerBadge;
    }

    public void setWorkerBadge(String workerBadge) {
        this.workerBadge = workerBadge;
    }

    public String getWorkerLocation() {
        return workerLocation;
    }

    public void setWorkerLocation(String workerLocation) {
        this.workerLocation = workerLocation;
    }

    // Job details getters and setters
    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    // Application metadata getters and setters
    public String getAppliedAt() {
        return appliedAt;
    }

    public void setAppliedAt(String appliedAt) {
        this.appliedAt = appliedAt;
    }
}
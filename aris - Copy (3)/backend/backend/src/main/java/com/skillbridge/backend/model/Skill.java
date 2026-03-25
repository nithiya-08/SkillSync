package com.skillbridge.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "skills")
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "worker_id", nullable = false)
    private int workerId;

    @Column(name = "skill_name", nullable = false)
    private String skillName;

    @Column(name = "skill_level", nullable = false)
    private String skillLevel;

    @Column(name = "certificate_path")
    private String certificatePath;

    public Skill() {
    }

    public Skill(int workerId, String skillName, String skillLevel, String certificatePath) {
        this.workerId = workerId;
        this.skillName = skillName;
        this.skillLevel = skillLevel;
        this.certificatePath = certificatePath;
    }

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

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public String getSkillLevel() {
        return skillLevel;
    }

    public void setSkillLevel(String skillLevel) {
        this.skillLevel = skillLevel;
    }

    public String getCertificatePath() {
        return certificatePath;
    }

    public void setCertificatePath(String certificatePath) {
        this.certificatePath = certificatePath;
    }
}

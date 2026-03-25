package com.skillbridge.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "workers")
public class Worker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(nullable = false)
    private String phone;
    
    @Column(nullable = false)
    private String password;
    
    @Column(nullable = false)
    private String location;
    
    @Column(nullable = false)
    private String skill;
    
    @Column(nullable = true)
    private String otherSkill;
    
    @Column(nullable = true)
    private String qualification;
    
    @Column(nullable = true)
    private String certificatePath;
    
    @Column(nullable = true)
    private String skillPassportId;

    @Column(nullable = true)
    private String availability;

    @Column(nullable = true, length = 200)
    private String about;

    // Default constructor
    public Worker() {
    }

    // Constructor with all fields
    public Worker(String name, String email, String phone, String password, String location, String skill, String otherSkill, String qualification, String certificatePath) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.location = location;
        this.skill = skill;
        this.otherSkill = otherSkill;
        this.qualification = qualification;
        this.certificatePath = certificatePath;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    public String getOtherSkill() {
        return otherSkill;
    }

    public void setOtherSkill(String otherSkill) {
        this.otherSkill = otherSkill;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getCertificatePath() {
        return certificatePath;
    }

    public void setCertificatePath(String certificatePath) {
        this.certificatePath = certificatePath;
    }

    public String getSkillPassportId() {
        return skillPassportId;
    }

    public void setSkillPassportId(String skillPassportId) {
        this.skillPassportId = skillPassportId;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }
}

package com.skillbridge.backend.model;

import jakarta.persistence.*;

@Entity
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int id;

    public String title;
    public String skill_required;
    public String location;
    public String budget;
    public int hirer_id;
}
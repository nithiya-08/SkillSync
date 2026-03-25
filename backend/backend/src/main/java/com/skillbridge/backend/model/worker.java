package com.skillbridge.backend.model;

import jakarta.persistence.*;

@Entity

public class worker {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int id;

    public String name;
    public String email;
    public String phone;
    public String password;
    public String location;
    public String skill;

    
}

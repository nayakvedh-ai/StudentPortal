package com.example.JavaDemoWorkshop.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class StudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String usn;
    private String branch;

    public StudentEntity() {}

    public StudentEntity(String name, String usn, String branch) {
        this.name = name;
        this.usn = usn;
        this.branch = branch;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getUsn() { return usn; }
    public String getBranch() { return branch; }

    public void setName(String name) { this.name = name; }
    public void setUsn(String usn) { this.usn = usn; }
    public void setBranch(String branch) { this.branch = branch; }
}
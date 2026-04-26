package com.example.studentcourseapp.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String department;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
private List<Student> students = new java.util.ArrayList<>();

    // Standard Getters and Setters (You can generate these in VS Code: 
    // Right-click > Source Action > Generate Getters and Setters)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}
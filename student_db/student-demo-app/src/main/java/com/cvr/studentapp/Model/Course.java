package com.cvr.studentapp.Model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private Long id;
    
    @NotBlank(message = "Course name is mandatory")
    @Size(min = 2, max = 100, message = "Course name must be between 2 and 100 characters")
    // related to characters
    private String name;

    
    @Min(value = 1, message = "Credits must be at least 1")
    @Max(value = 11, message = "Credits must be at most 11") // value related to numbers
    private int credits;

    // Constructors
    public Course() {}

    public Course(String name, int credits) {
        this.name = name;
        this.credits = credits; 
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }
}

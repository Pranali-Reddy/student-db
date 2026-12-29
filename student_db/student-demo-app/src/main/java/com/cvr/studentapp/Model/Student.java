package com.cvr.studentapp.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity(name = "student")
public class Student {
    @Id // Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generate the ID
    @Column(name = "student_id")
    private long id;

   @NotBlank(message = "Name is mandatory")
   @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    //@Column(name = "age", nullable = false)
    
    @Min(value = 18, message = "Age must be at least 18") // value related to numbers
    @Max(value = 20, message = "Age must be at most 20") // value related to numbers
    private int age;

    @ManyToOne
    private Course course;

    public Student() {
    }

    // public Student(long id, String name, int age) {
    //     this.id = id;
    //     this.name = name;
    //     this.age = age;
    // }
    public Student(String name, int age, Course course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Getters and setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Course getCourse() {
        return course;
    }
    public void setCourse(Course course) {
        this.course = course;
    }
}

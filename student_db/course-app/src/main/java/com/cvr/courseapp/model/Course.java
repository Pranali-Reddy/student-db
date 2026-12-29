package com.cvr.courseapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Course {
 @Id
 private int courseId;
 @Column
 private String courseName;
 @Column
 private int studentCount;
    
  public Course() {
    }
    public Course(int courseId, String courseName, int studentCount) {
    this.courseId = courseId;
    this.courseName = courseName;
    this.studentCount = studentCount;
    }

    public int getCourseId() {
        return courseId;
    }

    // public void setCourseId(String courseId) {
    //     this.courseId = courseId;
    // }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    



}

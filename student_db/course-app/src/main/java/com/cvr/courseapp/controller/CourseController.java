package com.cvr.courseapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.cvr.courseapp.exceptions.ResourseNotFoundException;
import com.cvr.courseapp.model.Course;
import com.cvr.courseapp.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }
    
    @PostMapping("/add")
    public Course addCourse(@RequestBody Course course) {
        return courseService.addCourse(course);
    }
    @GetMapping("/fetch")
    
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/{courseId}")
    public Course getCourseById(@PathVariable int courseId) {
        return courseService.getCourseById(courseId);
    }
     
    @PutMapping("/update/{courseId}")
    public Optional<Course> updateCourse(@PathVariable int courseId, @RequestBody Course course) {
        return courseService.updateCourse(courseId, course);
    }
    @DeleteMapping("/delete/{courseId}")
    public String  deleteCourse(@PathVariable int courseId) {   
        return courseService.deleteCourse(courseId);
    }

    @ExceptionHandler(ResourseNotFoundException.class)
    public ResponseEntity<String> handleResourseNotFoundException(ResourseNotFoundException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

}

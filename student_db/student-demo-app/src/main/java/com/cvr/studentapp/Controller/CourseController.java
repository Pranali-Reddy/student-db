package com.cvr.studentapp.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.cvr.studentapp.Model.Course;
import com.cvr.studentapp.Service.CourseService;
import com.cvr.studentapp.exceptions.CourseNotFoundException;

import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Course Controller", description = "APIs for managing courses")
@RestController
@RequestMapping("/courses")
public class CourseController {
    private CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<Course> saveCourse(@RequestBody Course course) {
        Course res=courseService.saveCourse(course);
        return ResponseEntity.ok(res);
    }
    
    @GetMapping
    public List<Course> findAllCourses() {
        return courseService.findAllCourses();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> findCourseById(@PathVariable Long id) {
        Course course = courseService.findCourseById(id).orElseThrow(() -> new CourseNotFoundException("Course not found with id: " + id));
        return ResponseEntity.ok(course);
    }

    @ExceptionHandler(CourseNotFoundException.class)
    public ResponseEntity<String> handleCourseNotFoundException(CourseNotFoundException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }   
}

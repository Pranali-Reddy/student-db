package com.cvr.courseapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.cvr.courseapp.exceptions.ResourseNotFoundException;
import com.cvr.courseapp.model.Course;
import com.cvr.courseapp.repository.CourseRepository;

@Service
public class CourseService {
    @Autowired
    CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    public Course getCourseById(int courseId) {
        return courseRepository.findById(courseId).orElseThrow(()-> new ResourseNotFoundException("id not Found"));
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();

    }

    public Optional<Course> updateCourse(int courseId, @RequestBody Course course) {
        Course c = courseRepository.findById(courseId).orElseThrow(()-> new ResourseNotFoundException("id not Found"));
        c.setCourseName(course.getCourseName());
        c.setStudentCount(course.getStudentCount());
        courseRepository.save(c);
        return Optional.of(c);
    }

    public String deleteCourse(@PathVariable int courseId) {
        Course c = courseRepository.findById(courseId).orElseThrow(()-> new ResourseNotFoundException("id not found"));
        courseRepository.delete(c);
        return "Course deleted successfully";
    }

}

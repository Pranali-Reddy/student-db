package com.cvr.studentapp.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cvr.studentapp.Model.Course;
import com.cvr.studentapp.Repository.CourseRepository;
import com.cvr.studentapp.exceptions.CourseNotFoundException;

@Service
public class CourseService {

    private CourseRepository courseRepository;
    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }
    
    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }
    
    public List<Course> findAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> findCourseById(Long id) {
        Optional<Course> res=courseRepository.findById(id);
        if(res.isPresent()) {
            return res;
        } else {
            throw new CourseNotFoundException("Course not found with id: " + id);
        }
    }



}

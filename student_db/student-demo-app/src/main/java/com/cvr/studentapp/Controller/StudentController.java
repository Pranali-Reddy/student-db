package com.cvr.studentapp.Controller;

import java.util.List;
import java.util.Optional;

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
import com.cvr.studentapp.Model.Student;
import com.cvr.studentapp.Service.CourseService;
import com.cvr.studentapp.Service.StudentService;
import com.cvr.studentapp.exceptions.CourseNotFoundException;
import com.cvr.studentapp.exceptions.StudentNotFoundException;

import io.swagger.v3.oas.annotations.tags.Tag;


@Tag(name = "Student Controller", description = "API for managing students")
@RestController
@RequestMapping("/students")
public class StudentController {

    private StudentService studentService;    
    private CourseService courseService;

    public StudentController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<Student> saveStudent(@RequestBody Student student) {
        Student res=studentService.saveStudent(student);
        return ResponseEntity.ok(res);
    }

    @GetMapping
    public ResponseEntity<List<Student>> findAllStudents() {
        List<Student> students = studentService.findAllStudents();
        return ResponseEntity.ok(students);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> findStudentById(@PathVariable int id) {
        Optional<Student> student = studentService.findStudentById(id);
        if(student.isPresent()) {
            return ResponseEntity.ok(student.get());
        } else {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }
                
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<Object> findStudentByName(@PathVariable String name) {
        Optional<Student> student = studentService.findStudentByName(name);
        if(student.isPresent()) {
            return ResponseEntity.ok(student.get());
        } else {
            throw new StudentNotFoundException("Student not found with name: " + name);
        }
    }

    @GetMapping("/age/{age}")
    public ResponseEntity<List<Student>> findStudentsByAgeLessThanEqual(@PathVariable int age) {
        List<Student> students = studentService.findStudentsByAgeLessThanEqual(age);
        return ResponseEntity.ok(students);
    }
    
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<String> handleStudentNotFoundException(StudentNotFoundException ex) {
        return new ResponseEntity<String>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    // @GetMapping("/course/{courseId}")
    // public ResponseEntity<Optional<Course>> findStudentsByCourse(@PathVariable Long courseId) {
    //     Optional<Course> course = courseService.findCourseById(courseId);
    //     return ResponseEntity.ok(course);
    // }
    
    @GetMapping("/course/{courseId}")
public ResponseEntity<List<Student>> findStudentsByCourse(@PathVariable Long courseId) {
    Optional<Course> course = courseService.findCourseById(courseId);

    if (course.isPresent()) {
        List<Student> students = studentService.findStudentsByCourse(course.get());
        return ResponseEntity.ok(students);
    }

    throw new CourseNotFoundException("Course not found with id: " + courseId);
}
}

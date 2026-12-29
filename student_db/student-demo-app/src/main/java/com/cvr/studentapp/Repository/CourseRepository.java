package com.cvr.studentapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cvr.studentapp.Model.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long>   {

}

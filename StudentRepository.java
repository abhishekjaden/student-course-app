package com.example.studentcourseapp.repository;

import com.example.studentcourseapp.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    
    // Requirement: Custom query with Inner Join
    @Query("SELECT s FROM Student s JOIN s.course c")
    List<Student> findAllStudentsWithCourses();
}
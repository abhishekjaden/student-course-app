package com.example.studentcourseapp.service;

import com.example.studentcourseapp.model.Student;
import com.example.studentcourseapp.model.Course;
import com.example.studentcourseapp.repository.StudentRepository;
import com.example.studentcourseapp.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;

    public StudentService(StudentRepository studentRepo, CourseRepository courseRepo) {
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAllStudentsWithCourses(); // Using your custom query
    }

    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    public void saveStudent(Student student) {
        studentRepo.save(student);
    }

    public Student getStudentById(Long id) {
        return studentRepo.findById(id).orElse(null);
    }
}
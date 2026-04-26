package com.example.studentcourseapp;

import com.example.studentcourseapp.model.Course;
import com.example.studentcourseapp.model.Student;
import com.example.studentcourseapp.repository.CourseRepository;
import com.example.studentcourseapp.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.ArrayList;

@Component
public class DataInitializer implements CommandLineRunner {

    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;

    public DataInitializer(StudentRepository studentRepo, CourseRepository courseRepo) {
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        // Create 1 Course
        Course javaCourse = new Course();
        javaCourse.setTitle("Java Programming");
        javaCourse.setDepartment("Computer Science");
        courseRepo.save(javaCourse);

        // Create 10 Students for that course
        for (int i = 1; i <= 10; i++) {
            Student student = new Student();
            student.setName("Student " + i);
            student.setEmail("student" + i + "@university.edu");
            student.setCourse(javaCourse);
            studentRepo.save(student);
        }
        
        System.out.println("Successfully prepopulated 1 course and 10 students!");
    }
}
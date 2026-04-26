package com.example.studentcourseapp.controller;

import com.example.studentcourseapp.model.Student;
import com.example.studentcourseapp.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // READ Operation
    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "list-students"; // Looks for /WEB-INF/views/list-students.jsp
    }

    // CREATE Operation (Show Form)
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("courses", studentService.getAllCourses());
        return "add-student";
    }

    // SAVE/UPDATE Operation
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("student") Student student) {
        try {
            studentService.saveStudent(student);
            return "redirect:/students";
        } catch (Exception e) {
            return "redirect:/students/add?error=integrity_violation";
        }
    }

    // UPDATE Operation (Show Edit Form)
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Student student = studentService.getStudentById(id);
        model.addAttribute("student", student);
        model.addAttribute("courses", studentService.getAllCourses());
        return "edit-student";
    }
}
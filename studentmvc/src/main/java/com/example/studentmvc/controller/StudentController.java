package com.example.studentmvc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.studentmvc.model.Student;
import com.example.studentmvc.service.StudentService;
import com.example.studentmvc.exception.DuplicateEmailException;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    // Load homepage
    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("students", service.getAllStudents());
        model.addAttribute("student", new Student());
        return "index";
    }

    // Add student
    @PostMapping("/add")
    public String addStudent(Student student, Model model){
        try {
            service.saveStudent(student);
            return "redirect:/";
        } catch (DuplicateEmailException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("students", service.getAllStudents());
            model.addAttribute("student", student);
            return "index";
        }
    }
}
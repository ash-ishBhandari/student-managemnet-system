package com.example.lms.controller;

import com.example.lms.model.Student;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController{

    @GetMapping
    public Student getStudent() {
        return new Student(1, "Ashish", "Computer Science");
    }

}


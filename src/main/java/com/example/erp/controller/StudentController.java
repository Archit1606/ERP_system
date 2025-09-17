package com.example.erp.controller;

import com.example.erp.model.Student;
import com.example.erp.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    private final StudentRepository studentRepo;
    public StudentController(StudentRepository studentRepo) {
        this.studentRepo = studentRepo;
    }

    @GetMapping("/profile")
    public Student getProfile(@RequestParam String username) {
        //  in real app we map username->refId->student. 
        return studentRepo.findAll().stream().findFirst().orElse(null);
    }
}

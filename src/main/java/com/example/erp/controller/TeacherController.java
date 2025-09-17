package com.example.erp.controller;

import com.example.erp.model.Exam;
import com.example.erp.repository.ExamRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/teacher")
public class TeacherController {

    private final ExamRepository examRepo;

    public TeacherController(ExamRepository examRepo) {
        this.examRepo = examRepo;
    }

    @PostMapping("/exams/upload")
    public ResponseEntity<?> uploadResult(@RequestBody Exam exam) {
        return ResponseEntity.ok(examRepo.save(exam));
    }
}

package com.example.erp.controller;

import com.example.erp.model.Parent;
import com.example.erp.repository.ParentRepository;
import com.example.erp.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/parent")
public class ParentController {
    private final ParentRepository parentRepo;
    private final StudentRepository studentRepo;
    public ParentController(ParentRepository parentRepo, StudentRepository studentRepo) {
        this.parentRepo = parentRepo;
        this.studentRepo = studentRepo;
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getStudent(@PathVariable Long studentId) {
        return ResponseEntity.of(studentRepo.findById(studentId));
    }

	public ParentRepository getParentRepo() {
		return parentRepo;
	}
}

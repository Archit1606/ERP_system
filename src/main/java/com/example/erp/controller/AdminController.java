package com.example.erp.controller;

import com.example.erp.model.Student;
import com.example.erp.model.Task;
import com.example.erp.repository.StudentRepository;
import com.example.erp.repository.TaskRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final StudentRepository studentRepo;
    private final TaskRepository taskRepo;

    public AdminController(StudentRepository studentRepo, TaskRepository taskRepo) {
        this.studentRepo = studentRepo;
        this.taskRepo = taskRepo;
    }

    @PostMapping("/student")
    public ResponseEntity<?> addStudent(@RequestBody Student s) {
        return ResponseEntity.ok(studentRepo.save(s));
    }

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    @PostMapping("/assign-task/{studentId}")
    public ResponseEntity<?> assignTask(@PathVariable Long studentId, @RequestBody Task task) {
        task.setStudentId(studentId);
        task.setCreatedAt(LocalDateTime.now());
        task.setStatus("PENDING");
        return ResponseEntity.ok(taskRepo.save(task));
    }
}

package com.example.erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.erp.model.Exam;

public interface ExamRepository extends JpaRepository<Exam, Long> {

}

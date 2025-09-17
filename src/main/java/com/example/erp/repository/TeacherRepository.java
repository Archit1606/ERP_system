package com.example.erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.erp.model.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {

}

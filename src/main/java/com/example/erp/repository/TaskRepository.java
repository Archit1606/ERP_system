package com.example.erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.erp.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long>{

}

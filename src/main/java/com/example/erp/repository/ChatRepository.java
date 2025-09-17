package com.example.erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.erp.model.Chat;

public interface ChatRepository extends JpaRepository<Chat, Long>{

}

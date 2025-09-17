package com.example.erp.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long assignedByAdminId;
    private Long studentId;
    private String title;
    private String description;
    private String status; // PENDING, SUBMITTED, REVIEWED
    private LocalDateTime createdAt;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getAssignedByAdminId() {
		return assignedByAdminId;
	}
	public void setAssignedByAdminId(Long assignedByAdminId) {
		this.assignedByAdminId = assignedByAdminId;
	}
	public Long getStudentId() {
		return studentId;
	}
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	@Override
	public String toString() {
		return "Task [id=" + id + ", assignedByAdminId=" + assignedByAdminId + ", studentId=" + studentId + ", title="
				+ title + ", description=" + description + ", status=" + status + ", createdAt=" + createdAt + "]";
	}
}

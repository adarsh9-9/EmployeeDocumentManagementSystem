package com.example.EmployeeDocumentManagementSystem.repository;

import com.example.EmployeeDocumentManagementSystem.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepository extends JpaRepository<Document, Long> {
}

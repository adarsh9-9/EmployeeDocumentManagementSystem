package com.example.EmployeeDocumentManagementSystem.repository;

import com.example.EmployeeDocumentManagementSystem.entity.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActivityRepository extends JpaRepository<Activity , Long> {
}

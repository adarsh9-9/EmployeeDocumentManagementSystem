package com.example.EmployeeDocumentManagementSystem.repository;

import com.example.EmployeeDocumentManagementSystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User , Long>{
}

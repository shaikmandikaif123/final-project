package com.assignment.leave_management_system.repository;

import com.assignment.leave_management_system.entity.Manager;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ManagerRepository extends JpaRepository<Manager,Long> {
    
    Optional<Manager> findByEmail(String email);
}


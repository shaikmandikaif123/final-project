package com.assignment.leave_management_system.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assignment.leave_management_system.entity.Employee;
// import com.assignment.leave_management_system.entity.Manager;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(String email);

    // Optional<Manager> findByLeaveBalance(Double leaveBalance);
    

}
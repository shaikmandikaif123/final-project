package com.assignment.leave_management_system.repository;


import com.assignment.leave_management_system.entity.Employee;
import com.assignment.leave_management_system.entity.LeaveRequest;
import com.assignment.leave_management_system.enums.LeaveStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {

    List<LeaveRequest> findByEmployee(Employee employee);

    List<LeaveRequest> findByStatus(LeaveStatus status);

    List<LeaveRequest> findByEmployee_Manager_IdAndStatus(
            Long managerId,
            LeaveStatus status
    );

    boolean existsByEmployee_IdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            Long employeeId,
            LocalDate endDate,
            LocalDate startDate
    );

       @Query("""
           SELECT COALESCE(SUM(l.leaveDays),0)
           FROM LeaveRequest l
           WHERE l.employee.id = :employeeId
           AND l.status = 'APPROVED'
           """)
    int getUsedLeaves(@Param("employeeId") Long employeeId);
}

package com.assignment.leave_management_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.assignment.leave_management_system.dto.LeaveBalanceDTO;
import com.assignment.leave_management_system.service.LeaveService;

@RestController
@RequestMapping("/leaves")
@CrossOrigin("*")
public class LeaveBalanceController {

    @Autowired
    private LeaveService leaveService;

    @GetMapping("/balance/{employeeId}")
    public LeaveBalanceDTO getLeaveBalance(@PathVariable Long employeeId) {
        return leaveService.getLeaveBalance(employeeId);
    }

}
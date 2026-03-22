package com.assignment.leave_management_system.controller;

import com.assignment.leave_management_system.dto.LeaveResponseDTO;
import com.assignment.leave_management_system.service.ManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/managers")
@CrossOrigin(origins = "http://localhost:4200") // better than "*"
public class ManagerController {

    @Autowired
    private ManagerService managerService;

    @GetMapping("/{managerId}/pending-leaves")
    public List<LeaveResponseDTO> getPendingLeaves(@PathVariable Long managerId) {
        return managerService.getPendingLeaves(managerId);
    }

    // ✅ APPROVE
    @PutMapping("/approve/{leaveId}")
    public ResponseEntity<?> approveLeave(@PathVariable Long leaveId) {

        managerService.approveLeave(leaveId);

        return ResponseEntity.ok(
                Map.of("message", "Leave Approved")
        );
    }

    // ✅ REJECT
    @PutMapping("/reject/{leaveId}")
    public ResponseEntity<?> rejectLeave(@PathVariable Long leaveId) {

        managerService.rejectLeave(leaveId);

        return ResponseEntity.ok(
                Map.of("message", "Leave Rejected")
        );
    }
}
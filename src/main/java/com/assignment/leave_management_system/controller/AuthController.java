package com.assignment.leave_management_system.controller;

import com.assignment.leave_management_system.dto.AuthResponseDTO;
import com.assignment.leave_management_system.dto.LoginRequestDTO;
import com.assignment.leave_management_system.dto.SignupRequestDTO;
import com.assignment.leave_management_system.service.AuthService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

@PostMapping("/signup")
public AuthResponseDTO signup(@RequestBody SignupRequestDTO request) {
    return authService.signup(request);
}

@PostMapping("/login")
public AuthResponseDTO login(@RequestBody LoginRequestDTO request) {
    return authService.login(request);
}

}
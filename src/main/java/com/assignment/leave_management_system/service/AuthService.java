package com.assignment.leave_management_system.service;

import com.assignment.leave_management_system.dto.AuthResponseDTO;
import com.assignment.leave_management_system.dto.LoginRequestDTO;
import com.assignment.leave_management_system.dto.SignupRequestDTO;


public interface AuthService {

    AuthResponseDTO signup(SignupRequestDTO request);

    AuthResponseDTO login(LoginRequestDTO request);

}
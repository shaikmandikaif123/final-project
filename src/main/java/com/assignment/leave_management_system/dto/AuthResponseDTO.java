package com.assignment.leave_management_system.dto;



public class AuthResponseDTO {

    private String token;
    private EmployeeDTO user;

    public AuthResponseDTO() {}

    public AuthResponseDTO(String token, EmployeeDTO user) {
        this.token = token;
        this.user = user;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public EmployeeDTO getUser() {
        return user;
    }

    public void setUser(EmployeeDTO user) {
        this.user = user;
    }

}

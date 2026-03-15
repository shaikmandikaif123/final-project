package com.assignment.leave_management_system.service.serviceImpl;

import com.assignment.leave_management_system.dto.AuthResponseDTO;
import com.assignment.leave_management_system.dto.EmployeeDTO;
import com.assignment.leave_management_system.dto.LoginRequestDTO;
import com.assignment.leave_management_system.dto.SignupRequestDTO;
import com.assignment.leave_management_system.entity.Employee;
import com.assignment.leave_management_system.entity.Manager;
import com.assignment.leave_management_system.repository.EmployeeRepository;
import com.assignment.leave_management_system.repository.ManagerRepository;
import com.assignment.leave_management_system.service.AuthService;

import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AuthServiceImpl implements AuthService {

    private final EmployeeRepository employeeRepository;
    private final ManagerRepository managerRepository;

    public AuthServiceImpl(EmployeeRepository employeeRepository,
                           ManagerRepository managerRepository) {
        this.employeeRepository = employeeRepository;
        this.managerRepository = managerRepository;
    }

    @Override
    public AuthResponseDTO signup(SignupRequestDTO request) {

        // check duplicate email
        if (employeeRepository.findByEmail(request.getEmail()).isPresent()
                || managerRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        if ("MANAGER".equalsIgnoreCase(request.getRole())) {

            Manager manager = new Manager();
            manager.setName(request.getName());
            manager.setEmail(request.getEmail());
            manager.setPassword(request.getPassword());

            managerRepository.save(manager);

            EmployeeDTO user = new EmployeeDTO(
                    manager.getId(),
                    manager.getName(),
                    manager.getEmail(),
                    "MANAGER"
            );

            return new AuthResponseDTO("dummy-token", user);
        }

        // EMPLOYEE SIGNUP
        Employee employee = new Employee();

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setPassword(request.getPassword());
        employee.setJoinDate(LocalDate.now());
        employee.setLeaveBalance(0.0);
        employee.setRole("EMPLOYEE");

        Manager manager = managerRepository
                .findByEmail(request.getManagerEmail())
                .orElseThrow(() -> new RuntimeException("Manager not found"));

        employee.setManager(manager);

        employeeRepository.save(employee);

        EmployeeDTO user = new EmployeeDTO(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                "EMPLOYEE"
        );

        return new AuthResponseDTO("dummy-token", user);
    }

    @Override
    public AuthResponseDTO login(LoginRequestDTO request) {

        // check manager login
        var manager = managerRepository.findByEmail(request.getEmail());

        if (manager.isPresent()) {

            Manager m = manager.get();

            if (!m.getPassword().equals(request.getPassword())) {
                throw new RuntimeException("Invalid password");
            }

            EmployeeDTO user = new EmployeeDTO(
                    m.getId(),
                    m.getName(),
                    m.getEmail(),
                    "MANAGER"
            );

            return new AuthResponseDTO("dummy-token", user);
        }

        // employee login
        Employee employee = employeeRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!employee.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        EmployeeDTO user = new EmployeeDTO(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                "EMPLOYEE"
        );

        return new AuthResponseDTO("dummy-token", user);
    }
}
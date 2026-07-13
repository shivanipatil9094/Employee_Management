package com.example.server.services;

import com.example.server.model.PaginatedResponse;
import com.example.server.model.dto.EmployeeDto;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto getEmployeeById(Long id);

    List<EmployeeDto> createEmployees(List<EmployeeDto> employeeDtoList);

    PaginatedResponse<EmployeeDto> getAllEmployees(int size , int pageNo, Sort sort);
}
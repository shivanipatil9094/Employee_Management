package com.example.server.services.impl;

import com.example.server.model.dto.EmployeeDto;
import com.example.server.model.Employee;
import com.example.server.model.PaginatedResponse;
import com.example.server.repository.EmployeeRepository;
import com.example.server.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired

    private PaginationResponseImpl paginationResponse;

    @Override
        public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = new Employee();
        employee.setId(employeeDto.getId());
        employee.setName(employeeDto.getName());
        employee.setAddress(employeeDto.getAddress());
        employee.setEmail(employeeDto.getEmail());
        employee.setContact(employeeDto.getContact());
        employee.setDepartment(employeeDto.getDepartment());
        Employee save = employeeRepository.save(employee);
        EmployeeDto dto = new EmployeeDto();
        dto.setId(save.getId());
        return dto;
    }

    @Override
    public EmployeeDto getEmployeeById(Long id) {
        Optional<Employee> byId = employeeRepository.findById(id);
        if(byId.isPresent()){
            EmployeeDto dto = new EmployeeDto();
            dto.setId(byId.get().getId());
            dto.setName(byId.get().getName());
            dto.setEmail(byId.get().getEmail());
            dto.setDepartment(byId.get().getDepartment());
            dto.setContact(byId.get().getContact());
            dto.setAddress(byId.get().getAddress());
            return dto;
        }
        return null;
    }

    @Override
    public PaginatedResponse<EmployeeDto> getAllEmployees(int size, int pageNo,Sort sort) {


        Pageable page = PageRequest.of(pageNo, size , sort);
        Page<Employee> all = employeeRepository.findAll(page);
        List<EmployeeDto> collect = all.getContent().stream().map(this::employeeResponse).toList();
        return paginationResponse.buildPaginatedResponse(collect, all);
    }


    @Override
    public List<EmployeeDto> createEmployees(List<EmployeeDto> employeeDtoList) {
//        List<Employee> employeeList = new ArrayList<>();
//        employeeDtoList.forEach(e-> {
//            Employee employee = employeeResponse(e);
//            employeeList.add(employee);
//        });
//        List<Employee> employeeList1 = employeeRepository.saveAll(employeeList);
//        List<EmployeeDto> employeeDtos = new ArrayList<>();
//        employeeList1.forEach(r-> {
//            EmployeeDto employeeDto = employeeRequest(r);
//            employeeDtos.add(employeeDto);
//        });
//        return employeeDtos;

        //java8 features learn
        Stream<Employee> employeeStream = employeeDtoList.stream().toList().stream().map(this::employeeRequest);
        List<Employee> employeeList = employeeRepository.saveAll(employeeStream.toList());
        return employeeList.stream().toList().stream().map(this::employeeResponse).toList();

    }


    //dto-class --> request
    //class - dto -->response
    public EmployeeDto employeeResponse(Employee employee){
        EmployeeDto employeeDto = new EmployeeDto();
        employeeDto.setId(employee.getId());
        //while inserting we are not consider id
        employeeDto.setName(employee.getName());
        employeeDto.setEmail(employee.getEmail());
        employeeDto.setDepartment(employee.getDepartment());
        employeeDto.setContact(employee.getContact());
        employeeDto.setAddress(employee.getAddress());
        return employeeDto;

    }

    public Employee employeeRequest(EmployeeDto employeeDto){
        Employee employee = new Employee();
        //employeeDto.setId(employee.getId());
        //while inserting we are not consider id
        employee.setId(employeeDto.getId());
        employee.setName(employeeDto.getName());
        employee.setEmail(employeeDto.getEmail());
        employee.setDepartment(employeeDto.getDepartment());
        employee.setContact(employeeDto.getContact());
        employee.setAddress(employeeDto.getAddress());
        return employee;

    }

}
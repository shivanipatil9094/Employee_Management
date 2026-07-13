package com.example.server.controller;

import com.example.server.model.dto.EmployeeDto;
import com.example.server.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/create-employee")
    //here we are passing direct student entity but by using DTO we'll create reference class having only setter and getters
    public ResponseEntity<?> createEmployee(@RequestBody EmployeeDto employee){

        try{
            return ResponseEntity.ok(employeeService.createEmployee(employee));
        }catch (Exception e) {
            System.out.println(e);
            return ResponseEntity.status(HttpStatus.ALREADY_REPORTED).body("Employee already exist");
        }
    }

    @PostMapping("/create-employee-list")
    //here we are passing direct student entity but by using DTO we'll create reference class having only setter and getters
    public ResponseEntity<?> createEmployees(@RequestBody List<EmployeeDto> employee){

        try{
            return ResponseEntity.ok(employeeService.createEmployees(employee));
        }catch (Exception e) {
            System.out.println(e);
            return ResponseEntity.status(HttpStatus.ALREADY_REPORTED).body("Employee already exist");
        }
    }

    @GetMapping("/get-employee-by-id/{id}")
    //pathvariable store the data into url instead of requestparam store into sessions in headers
    public ResponseEntity<?> getEmployeeById(@PathVariable("id") Long id){
        EmployeeDto empbyid = employeeService.getEmployeeById(id);
        if(empbyid!=null){
            return  ResponseEntity.ok(empbyid);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee Not exist");
    }

    @GetMapping("/get-all-employee")
    public ResponseEntity<?> getAllEmployees(
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "pageNo", defaultValue = "0") int pageNo,
            @RequestParam(value = "direction", defaultValue = "asc") String direction,
            @RequestParam(value = "sortBy") String sortBy


    ){
        Sort sort= direction.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        return ResponseEntity.ok(employeeService.getAllEmployees(size,pageNo,sort));

    }
}
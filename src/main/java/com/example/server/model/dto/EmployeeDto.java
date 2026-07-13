package com.example.server.model.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class EmployeeDto {

    private Long id;

    private String name;

    private String email;
    private String address;
    private String contact;
    private String department;
}
package com.example.server.model;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor  // all parameters consist
@NoArgsConstructor   // default constructor
@Setter
@Getter
@ToString
@Entity

public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(unique = true)
    private String email;
    private String address;
    private String contact;
    private String department;


}
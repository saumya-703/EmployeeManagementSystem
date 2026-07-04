package com.example.EmployeeManagement.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {
    @Id
    int id;
    private String name;
    private String email;
    private String dept;
    private Double salary;
}

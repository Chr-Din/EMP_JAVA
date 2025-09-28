package com.example.employeemanagement.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity
@Table(name = "employees")
public class Employee {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    private LocalDate dateOfBirth;
    private BigDecimal salary;
    private String address;
    private String role;
    private LocalDate joiningDate;
    private Double yearlyBonusPercent;
    @ManyToOne @JoinColumn(name = "department_id")
    private Department department;
    @ManyToOne @JoinColumn(name = "reporting_manager_id")
    private Employee reportingManager;
    // getters/setters
}
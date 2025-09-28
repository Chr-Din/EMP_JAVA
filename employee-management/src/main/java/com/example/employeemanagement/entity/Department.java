package com.example.employeemanagement.entity;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;
@Entity
@Table(name = "departments")
public class Department {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String name;
    private LocalDate creationDate;
    @OneToOne @JoinColumn(name = "department_head_id")
    private Employee departmentHead;
    @OneToMany(mappedBy = "department")
    private List<Employee> employees;
    // getters/setters
}
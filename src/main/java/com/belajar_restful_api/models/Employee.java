package com.belajar_restful_api.models;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "employees")
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employeeId")
    private Long employeeId;


    @Column(name = "employee_name", length = 45, nullable = false)
    private String employeeName;


    @ManyToOne
    @JoinColumn(name = "department_id", referencedColumnName = "depId")
    private Department department;
}
package com.belajar_restful_api.models;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore; // Tambahkan import ini

import java.util.List;
import java.util.Set;

@Entity
@Table(name = "departments")
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "depId")
    private Long depId;

    @Column(name = "department_name", length = 25, nullable = false, unique = true)
    private String departmentName;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore // Tambahkan ini untuk menghindari infinite recursion
    private List<Employee> employees;
}
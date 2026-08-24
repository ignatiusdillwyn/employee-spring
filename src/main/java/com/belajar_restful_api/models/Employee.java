package com.belajar_restful_api.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
    @NotBlank(message = "Nama karyawan tidak boleh kosong")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "Nama karyawan hanya boleh mengandung huruf dan spasi (tidak boleh angka)")
    private String employeeName;


    @ManyToOne
    @JoinColumn(name = "department_id", referencedColumnName = "depId")
    private Department department;
}
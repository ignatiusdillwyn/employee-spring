package com.belajar_restful_api.repository;

import com.belajar_restful_api.models.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{
    @Query("SELECT e FROM Employee e WHERE e.employeeName = ?1")
    Optional<Employee> findByName(String name);
}

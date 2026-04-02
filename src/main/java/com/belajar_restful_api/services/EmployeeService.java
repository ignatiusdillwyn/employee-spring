package com.belajar_restful_api.services;

import com.belajar_restful_api.dto.Response;
import com.belajar_restful_api.models.Department;
import com.belajar_restful_api.models.Employee;
import com.belajar_restful_api.repository.DepartmentRepository;
import com.belajar_restful_api.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Objects;
import java.util.Set;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public Response addEmployee(Employee employee) {
//        Optional<Employee> optionalEmployee = employeeRepository.findByName(employee.getEmployeeName());
//        if (optionalEmployee.isPresent()) {
//            throw new IllegalStateException("Name already exist");
//        }

        employeeRepository.save(employee);
        Response response = new Response();
        response.setData(employee);
        response.setStatus(HttpStatus.CREATED.value());
        response.setMessage("Employee created successfully");

        return  response;
    }

    public Response getEmployee() {
        List<Employee> listEmployee = this.employeeRepository.findAll();

//        Employee employee = listEmployee.get(4);
//        if (employee != null && employee.getDepartment() != null) {
//            Department department = employee.getDepartment();
//            System.out.println("Department Name: " + department.getDepartmentName()); // Ambil spesifik
//
//            List<Employee> employees = department.getEmployees();
//            System.out.println("Jumlah employees di department: " + employees.size());
//
//            // Tampilkan detail employees
//            for (Employee emp : employees) {
//                System.out.println(" - " + emp.getEmployeeName());
//            }
//        } else {
//            System.out.println("Employee atau department tidak ditemukan");
//        }

        Response response = new Response();
        response.setData(listEmployee);
        response.setStatus(HttpStatus.CREATED.value());
        response.setMessage("Get All Employee successfully");

        return response;
    }

    public Response deleteEmployee(Long id) {
        boolean find = employeeRepository.existsById(id);
        if (!find) {
            throw new IllegalStateException("Employee not found");
        }
        employeeRepository.deleteById(id);

        Response response = new Response();
        response.setStatus(HttpStatus.CREATED.value());
        response.setMessage("Employee id " + id + " deleted successfully");

        return response;
    }

    public Response updateEmployee(Long id, String name, Long department_id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(
                () -> new IllegalStateException("Employee not found")
        );


        boolean departement_id_found = departmentRepository.existsById(department_id);

        if (departement_id_found) {
            Optional<Department> departmentOpt = departmentRepository.findById(department_id);
            Department department = departmentOpt.orElse(null);
            employee.setDepartment(department);
        } else {
            throw new IllegalStateException("Department not found");
        }

        if (name != null && name.length() > 0 && !employee.getEmployeeName().equals(name)) {
            employee.setEmployeeName(name);
        }

        employeeRepository.save(employee);

        Employee employeeUpdated = employeeRepository.findById(id).orElseThrow(
                () -> new IllegalStateException("Employee not found")
        );

        Response response = new Response();
        response.setData(employeeUpdated);
        response.setStatus(HttpStatus.CREATED.value());
        response.setMessage("Employee id " + id + " updated successfully");
        return response;
    }
}

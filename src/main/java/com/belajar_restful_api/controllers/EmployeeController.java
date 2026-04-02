package com.belajar_restful_api.controllers;

import com.belajar_restful_api.models.Employee;
import com.belajar_restful_api.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import io.jsonwebtoken.Claims;
import com.belajar_restful_api.dto.Response;
import com.belajar_restful_api.config.JwtService;

import java.util.ArrayList;
import java.util.Map;

@RestController
@RequestMapping(path = "api/employees")
public class EmployeeController {
    private final EmployeeService employeeService;
    private final JwtService jwtService;

    @Autowired
    public EmployeeController(EmployeeService employeeService, JwtService jwtService) {
        this.employeeService = employeeService;
        this.jwtService = jwtService;
    }

    @GetMapping(path = "allEmployees")
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAllEmployees(@RequestHeader("Authorization") String authorizationHeader) {
        try {

            // Extract token dari header
            String token = null;
            if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
                token = authorizationHeader.substring(7); // Hapus "Bearer " dari awal
            }

            // Log atau validasi token
            System.out.println("Token received: " + token);

            // Anda bisa validasi token disini
            if (token == null) {
                return ResponseEntity.status(401).body("Invalid token");
            }

            //Extra data from token
            Claims claims = jwtService.extractAllClaims(token);
            System.out.println("All claims: " + claims);

            Response response = this.employeeService.getEmployee();
            return ResponseEntity
                    .status(response.getStatus())
                    .body(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PostMapping(path = "addEmployee")
//    @PreAuthorize("hasRole('POST')")
    public ResponseEntity<?> addEmployee(@RequestBody Employee employee) {
        try {
            Response response = this.employeeService.addEmployee(employee);

//            HttpStatus
            return ResponseEntity
                    .status(response.getStatus())  // HTTP 201 Created
                    .body(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @DeleteMapping(path = "delete/{employeeId}")
    public ResponseEntity<?> deleteEmployee(@PathVariable("employeeId") Long id) {
        try {
            Response response = employeeService.deleteEmployee(id);

            return ResponseEntity
                    .status(response.getStatus())  // HTTP 201 Created
                    .body(response);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of(
                            "status", 404,
                            "message", e.getMessage()
                    ));
        }
    }

    @PutMapping(path = "updateEmployee/{employeeId}")
    public ResponseEntity<?> updateEmployee
            (@PathVariable("employeeId") Long id,
             @RequestParam(required = false) String name,
             @RequestParam(required = false) Long departement_id) {
        try {
            Response response = employeeService.updateEmployee(id, name, departement_id);

            return ResponseEntity
                    .status(response.getStatus())  // HTTP 201 Created
                    .body(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }
}



//Contoh permission dengan role
//@RestController
//public class ApiController {
//
//    @GetMapping("/admin-only")
//    @PreAuthorize("hasRole('ADMIN')") // Hanya ADMIN
//    public String adminOnly() {
//        return "Hanya admin";
//    }
//
//    @GetMapping("/user-profile")
//    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')") // USER dan ADMIN
//    public String userProfile() {
//        return "Profile user";
//    }
//
//    @GetMapping("/public")
//    @PermitAll // Semua orang (termasuk tidak login)
//    public String publicInfo() {
//        return "Info publik";
//    }
//}

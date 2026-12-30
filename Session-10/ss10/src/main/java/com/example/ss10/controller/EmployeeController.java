package com.example.ss10.controller;

import com.example.ss10.model.Employee;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

  @GetMapping
  public ResponseEntity<List<Employee>> getAllEmployees() {
    List<Employee> employees = List.of(
        new Employee(1L, "Nguyễn Văn An", 15000000.0),
        new Employee(2L, "Trần Thị Bình", 18000000.0),
        new Employee(3L, "Lê Minh Cường", 22000000.0));
    return ResponseEntity.ok(employees);
  }
}

package com.example.session_02.controller;

import com.example.session_02.model.Employee;
import com.example.session_02.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

  private final EmployeeService employeeService;

  @Autowired
  public EmployeeController(EmployeeService employeeService) {
    this.employeeService = employeeService;
  }

  @GetMapping
  public List<Employee> getAllEmployees() {
    return employeeService.getAllEmployees();
  }

  @GetMapping("/{id}")
  public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
    Employee emp = employeeService.getEmployeeById(id);
    if (emp == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(emp);
  }

  @PostMapping
  public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
    Employee created = employeeService.createEmployee(employee);
    return ResponseEntity.status(HttpStatus.CREATED).body(created);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
    Employee updated = employeeService.updateEmployee(id, employee);
    if (updated == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(updated);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
    boolean deleted = employeeService.deleteEmployee(id);
    if (!deleted) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Không tìm thấy nhân viên ID = " + id);
    }
    return ResponseEntity.ok("Đã xóa nhân viên ID = " + id);
  }
}

package com.example.session_02.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.session_02.model.Employee;
import com.example.session_02.repository.EmployeeRepository;

import java.util.List;

@Service
public class EmployeeService {

  private final EmployeeRepository employeeRepository;

  @Autowired
  public EmployeeService(EmployeeRepository employeeRepository) {
    this.employeeRepository = employeeRepository;
  }

  public List<Employee> getAllEmployees() {
    return employeeRepository.findAll();
  }

  public Employee getEmployeeById(Long id) {
    return employeeRepository.findById(id).orElse(null);
  }

  public Employee createEmployee(Employee employee) {
    return employeeRepository.save(employee);
  }

  public Employee updateEmployee(Long id, Employee updatedInfo) {
    Employee existing = getEmployeeById(id);
    if (existing == null) {
      return null;
    }
    existing.setFullName(updatedInfo.getFullName());
    existing.setEmail(updatedInfo.getEmail());
    existing.setDepartment(updatedInfo.getDepartment());
    return employeeRepository.save(existing);
  }

  public boolean deleteEmployee(Long id) {
    return employeeRepository.deleteById(id);
  }
}

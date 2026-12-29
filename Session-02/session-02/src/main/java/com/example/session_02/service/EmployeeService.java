package com.example.session_02.service;

import com.example.session_02.model.Employee;
import com.example.session_02.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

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
    return employeeRepository.findById(id)
        .orElseThrow(() -> new NoSuchElementException("Không tìm thấy nhân viên có ID = " + id));
  }

  public Employee createEmployee(Employee employee) {
    if (employee.getFullName() == null || employee.getFullName().isBlank()) {
      throw new IllegalArgumentException("Tên nhân viên không được để trống");
    }
    return employeeRepository.save(employee);
  }

  public Employee updateEmployee(Long id, Employee updatedInfo) {
    Employee existing = getEmployeeById(id); // Tự động ném lỗi nếu không thấy ID
    existing.setFullName(updatedInfo.getFullName());
    existing.setEmail(updatedInfo.getEmail());
    existing.setDepartment(updatedInfo.getDepartment());
    return employeeRepository.save(existing);
  }

  public void deleteEmployee(Long id) {
    boolean deleted = employeeRepository.deleteById(id);
    if (!deleted) {
      throw new NoSuchElementException("Không tìm thấy nhân viên có ID = " + id + " để xóa");
    }
  }
}

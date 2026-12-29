package com.example.session_02.repository;

import org.springframework.stereotype.Repository;

import com.example.session_02.model.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeRepository {

  private final List<Employee> employees = new ArrayList<>();

  public EmployeeRepository() {
    employees.add(new Employee(1L, "Nguyễn Văn An", "an.nguyen@company.com", "IT"));
    employees.add(new Employee(2L, "Trần Thị Bình", "binh.tran@company.com", "HR"));
    employees.add(new Employee(3L, "Lê Minh Cường", "cuong.le@company.com", "Finance"));
  }

  public List<Employee> findAll() {
    return employees;
  }

  public Optional<Employee> findById(Long id) {
    return employees.stream()
        .filter(emp -> emp.getId().equals(id))
        .findFirst();
  }

  public Employee save(Employee employee) {
    if (employee.getId() == null) {
      long nextId = employees.stream()
          .mapToLong(Employee::getId)
          .max()
          .orElse(0L) + 1;
      employee.setId(nextId);
      employees.add(employee);
      return employee;
    }

    // Nếu đã có ID thì cập nhật
    for (int i = 0; i < employees.size(); i++) {
      if (employees.get(i).getId().equals(employee.getId())) {
        employees.set(i, employee);
        return employee;
      }
    }
    employees.add(employee);
    return employee;
  }

  public boolean deleteById(Long id) {
    return employees.removeIf(emp -> emp.getId().equals(id));
  }
}

package com.example.spring_project.controller;

import com.example.spring_project.dto.StudentDTO;
import com.example.spring_project.exception.StudentNotFoundException;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

  @PostMapping
  public ResponseEntity<String> createStudent(@Valid @RequestBody StudentDTO studentDTO) {
    return ResponseEntity.ok("Thêm sinh viên thành công");
  }

  private final List<StudentDTO> students = List.of(
      new StudentDTO("Nguyễn Văn An", "CNTT", 20, 8.5, "SV0001"),
      new StudentDTO("Trần Thị Bình", "Kinh tế", 21, 9.0, "SV0002"),
      new StudentDTO("Lê Minh Cường", "Thiết kế", 19, 7.8, "SV0003"));

  @GetMapping("/{id}")
  public ResponseEntity<StudentDTO> getStudentById(@PathVariable int id) {
    if (id < 1 || id > students.size()) {
      throw new StudentNotFoundException("Sinh viên không tồn tại");
    }
    return ResponseEntity.ok(students.get(id - 1));
  }
}

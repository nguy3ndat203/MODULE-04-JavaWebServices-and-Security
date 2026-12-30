package com.example.spring_project.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class StudentDTO {

  @NotBlank(message = "Họ tên không được để trống")
  @Size(min = 5, max = 100, message = "Họ tên phải có độ dài từ 5 đến 100 ký tự")
  private String fullName;

  @NotBlank(message = "Chuyên ngành không được để trống")
  private String major;

  @NotNull(message = "Tuổi không được để trống")
  @Min(value = 18, message = "Sinh viên đại học phải từ 18 tuổi trở lên")
  private Integer age;

  @NotNull(message = "Điểm GPA không được để trống")
  @Min(value = 0, message = "Điểm GPA phải lớn hơn hoặc bằng 0.0")
  @Max(value = 10, message = "Điểm GPA phải nhỏ hơn hoặc bằng 10.0")
  private Double gpa;

  @NotBlank(message = "Mã sinh viên không được để trống")
  @Pattern(regexp = "^SV\\d{4}$", message = "Mã sinh viên phải có định dạng SVxxxx (VD: SV0001)")
  private String studentCode;

  public StudentDTO() {
  }

  public StudentDTO(String fullName, String major, Integer age, Double gpa, String studentCode) {
    this.fullName = fullName;
    this.major = major;
    this.age = age;
    this.gpa = gpa;
    this.studentCode = studentCode;
  }

  // Getter & Setter
  public String getFullName() {
    return fullName;
  }

  public void setFullName(String fullName) {
    this.fullName = fullName;
  }

  public String getMajor() {
    return major;
  }

  public void setMajor(String major) {
    this.major = major;
  }

  public Integer getAge() {
    return age;
  }

  public void setAge(Integer age) {
    this.age = age;
  }

  public Double getGpa() {
    return gpa;
  }

  public void setGpa(Double gpa) {
    this.gpa = gpa;
  }

  public String getStudentCode() {
    return studentCode;
  }

  public void setStudentCode(String studentCode) {
    this.studentCode = studentCode;
  }
}

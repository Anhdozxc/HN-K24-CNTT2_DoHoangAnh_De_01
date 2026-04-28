package com.example.studentmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

// Đánh dấu class này là bảng trong database MySQL
@Entity
@Table(name = "students")
public class Student {

    // Khóa chính, tự tăng
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Mã SV: bắt buộc, duy nhất, định dạng SV + 4 chữ số
    @NotBlank(message = "Mã sinh viên không được để trống")
    @Pattern(regexp = "^SV\\d{4}$", message = "Mã SV phải có dạng SV + 4 chữ số (VD: SV1234)")
    @Column(unique = true, nullable = false, length = 10)
    private String studentCode;

    // Họ tên: bắt buộc, 5 đến 100 ký tự
    @NotBlank(message = "Họ tên không được để trống")
    @Size(min = 5, max = 100, message = "Họ tên phải từ 5 đến 100 ký tự")
    @Column(nullable = false, length = 100)
    private String fullName;

    // Email: bắt buộc, đúng định dạng, duy nhất
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng (phải có @ và .)")
    @Column(unique = true, nullable = false, length = 100)
    private String email;

    // Ngành: bắt buộc - kiểm tra giá trị hợp lệ trong Controller
    @NotBlank(message = "Vui lòng chọn ngành học")
    @Column(nullable = false, length = 20)
    private String major;

    // GPA: bắt buộc, từ 0.0 đến 10.0
    @NotNull(message = "GPA không được để trống")
    @DecimalMin(value = "0.0", message = "GPA tối thiểu là 0.0")
    @DecimalMax(value = "10.0", message = "GPA tối đa là 10.0")
    @Column(nullable = false)
    private Double gpa;

    // Constructor mặc định - JPA bắt buộc phải có
    public Student() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStudentCode() { return studentCode; }
    public void setStudentCode(String studentCode) { this.studentCode = studentCode; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    public Double getGpa() { return gpa; }
    public void setGpa(Double gpa) { this.gpa = gpa; }
}

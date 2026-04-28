package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import org.springframework.data.domain.Sort;

import java.util.List;

// Interface định nghĩa những việc Service phải làm
// Tách interface ra để dễ thay đổi cách cài đặt sau này
public interface StudentService {

    // Lấy toàn bộ danh sách sinh viên có sắp xếp
    List<Student> findAll(Sort sort);

    // Tìm kiếm theo từ khóa (tên hoặc mã SV) có sắp xếp
    List<Student> search(String keyword, Sort sort);

    // Tìm một sinh viên theo ID
    Student findById(Long id);

    // Lưu sinh viên - dùng cho cả thêm mới và cập nhật
    void save(Student student);

    // Xóa sinh viên theo ID
    void deleteById(Long id);

    // Kiểm tra mã SV tồn tại (thêm mới)
    boolean existsByStudentCode(String studentCode);

    // Kiểm tra email tồn tại (thêm mới)
    boolean existsByEmail(String email);

    // Kiểm tra mã SV tồn tại, bỏ qua SV hiện tại (cập nhật)
    boolean existsByStudentCodeAndIdNot(String studentCode, Long id);

    // Kiểm tra email tồn tại, bỏ qua SV hiện tại (cập nhật)
    boolean existsByEmailAndIdNot(String email, Long id);
}

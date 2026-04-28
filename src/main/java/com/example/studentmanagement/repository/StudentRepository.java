package com.example.studentmanagement.repository;

import com.example.studentmanagement.model.Student;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Spring Data JPA tự tạo câu SQL dựa theo tên hàm (không cần viết SQL thủ công)
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Tìm theo tên HOẶC mã SV, không phân biệt hoa thường, có sắp xếp
    // ContainingIgnoreCase = LIKE '%keyword%'
    List<Student> findByFullNameContainingIgnoreCaseOrStudentCodeContainingIgnoreCase(
            String fullName, String studentCode, Sort sort);

    // Kiểm tra mã SV đã có trong database chưa (dùng khi thêm mới)
    boolean existsByStudentCode(String studentCode);

    // Kiểm tra email đã có chưa (dùng khi thêm mới)
    boolean existsByEmail(String email);

    // Kiểm tra mã SV trùng nhưng loại trừ chính SV đang sửa (dùng khi cập nhật)
    boolean existsByStudentCodeAndIdNot(String studentCode, Long id);

    // Kiểm tra email trùng nhưng loại trừ chính SV đang sửa (dùng khi cập nhật)
    boolean existsByEmailAndIdNot(String email, Long id);
}

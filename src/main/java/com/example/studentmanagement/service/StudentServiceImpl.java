package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

// @Service: Spring quản lý bean này, inject vào Controller tự động
@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Lấy toàn bộ SV, sắp xếp theo tham số truyền vào
    @Override
    public List<Student> findAll(Sort sort) {
        return studentRepository.findAll(sort);
    }

    // Tìm kiếm: truyền keyword 2 lần vì hàm OR cần 2 tham số riêng
    @Override
    public List<Student> search(String keyword, Sort sort) {
        return studentRepository
                .findByFullNameContainingIgnoreCaseOrStudentCodeContainingIgnoreCase(
                        keyword, keyword, sort);
    }

    // Tìm theo ID, ném lỗi nếu không thấy
    @Override
    public Student findById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên ID: " + id));
    }

    // JPA tự phân biệt INSERT hay UPDATE dựa vào id có null không
    @Override
    public void save(Student student) {
        studentRepository.save(student);
    }

    @Override
    public void deleteById(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    public boolean existsByStudentCode(String studentCode) {
        return studentRepository.existsByStudentCode(studentCode);
    }

    @Override
    public boolean existsByEmail(String email) {
        return studentRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByStudentCodeAndIdNot(String studentCode, Long id) {
        return studentRepository.existsByStudentCodeAndIdNot(studentCode, id);
    }

    @Override
    public boolean existsByEmailAndIdNot(String email, Long id) {
        return studentRepository.existsByEmailAndIdNot(email, id);
    }
}

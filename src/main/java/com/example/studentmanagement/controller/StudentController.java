package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {

    // Danh sách ngành hợp lệ theo yêu cầu đề bài
    private static final List<String> DANH_SACH_NGANH = List.of("CNTT", "Kinh tế", "Ngoại ngữ");

    @Autowired
    private StudentService studentService;

    // DANH SÁCH - hỗ trợ tìm kiếm và sắp xếp
    // GET /students?keyword=&sortField=studentCode&sortDir=asc
    @GetMapping
    public String danhSach(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "studentCode") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            Model model) {

        // Tạo đối tượng Sort từ tham số URL
        Sort sort = sortDir.equals("asc")
                ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();

        // Lấy danh sách: tìm kiếm nếu có keyword, lấy tất cả nếu không
        List<Student> danhSach;
        if (keyword.isBlank()) {
            danhSach = studentService.findAll(sort);
        } else {
            danhSach = studentService.search(keyword, sort);
        }

        model.addAttribute("students", danhSach);
        model.addAttribute("keyword", keyword);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        // Chiều ngược lại - dùng khi click vào tiêu đề cột để toggle ASC/DESC
        model.addAttribute("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc");

        return "student/list";
    }

    // HIỂN THỊ FORM THÊM MỚI
    // GET /students/add
    @GetMapping("/add")
    public String showFormThem(Model model) {
        model.addAttribute("student", new Student()); // Object rỗng để bind form
        model.addAttribute("danhSachNganh", DANH_SACH_NGANH);
        return "student/form";
    }

    // XỬ LÝ THÊM MỚI
    // POST /students/add
    @PostMapping("/add")
    public String themMoi(
            @Valid @ModelAttribute Student student, // @Valid kích hoạt các annotation trong Student.java
            BindingResult result,                    // Chứa danh sách lỗi validation
            Model model) {

        // Kiểm tra mã SV đã tồn tại trong database chưa
        if (student.getStudentCode() != null && !student.getStudentCode().isBlank()
                && studentService.existsByStudentCode(student.getStudentCode())) {
            result.rejectValue("studentCode", "err", "Mã sinh viên đã tồn tại");
        }

        // Kiểm tra email đã tồn tại trong database chưa
        if (student.getEmail() != null && !student.getEmail().isBlank()
                && studentService.existsByEmail(student.getEmail())) {
            result.rejectValue("email", "err", "Email đã tồn tại trong hệ thống");
        }

        // Kiểm tra ngành có thuộc danh sách cho phép không
        if (student.getMajor() != null && !DANH_SACH_NGANH.contains(student.getMajor())) {
            result.rejectValue("major", "err", "Vui lòng chọn ngành hợp lệ");
        }

        // Nếu có lỗi: giữ nguyên dữ liệu đã nhập, trả về form
        if (result.hasErrors()) {
            model.addAttribute("danhSachNganh", DANH_SACH_NGANH);
            return "student/form";
        }

        // Không lỗi: lưu vào database rồi về danh sách
        studentService.save(student);
        return "redirect:/students";
    }

    // HIỂN THỊ FORM SỬA
    // GET /students/edit/{id}
    @GetMapping("/edit/{id}")
    public String showFormSua(@PathVariable Long id, Model model) {
        // Lấy dữ liệu cũ từ database để bind vào form
        Student student = studentService.findById(id);
        model.addAttribute("student", student);
        model.addAttribute("danhSachNganh", DANH_SACH_NGANH);
        return "student/form";
    }

    // XỬ LÝ CẬP NHẬT
    // POST /students/edit/{id}
    @PostMapping("/edit/{id}")
    public String capNhat(
            @PathVariable Long id,
            @Valid @ModelAttribute Student student,
            BindingResult result,
            Model model) {

        // Kiểm tra mã SV trùng nhưng loại trừ chính SV này (tránh báo lỗi với chính nó)
        if (student.getStudentCode() != null && !student.getStudentCode().isBlank()
                && studentService.existsByStudentCodeAndIdNot(student.getStudentCode(), id)) {
            result.rejectValue("studentCode", "err", "Mã sinh viên đã tồn tại");
        }

        // Kiểm tra email trùng nhưng loại trừ chính SV này
        if (student.getEmail() != null && !student.getEmail().isBlank()
                && studentService.existsByEmailAndIdNot(student.getEmail(), id)) {
            result.rejectValue("email", "err", "Email đã tồn tại trong hệ thống");
        }

        // Kiểm tra ngành hợp lệ
        if (student.getMajor() != null && !DANH_SACH_NGANH.contains(student.getMajor())) {
            result.rejectValue("major", "err", "Vui lòng chọn ngành hợp lệ");
        }

        // Nếu có lỗi: giữ nguyên dữ liệu, hiện lại form
        if (result.hasErrors()) {
            model.addAttribute("danhSachNganh", DANH_SACH_NGANH);
            return "student/form";
        }

        // Gán ID để JPA biết đây là UPDATE (id != null) chứ không phải INSERT
        student.setId(id);
        studentService.save(student);
        return "redirect:/students";
    }

    // XÓA SINH VIÊN
    // GET /students/delete/{id}
    @GetMapping("/delete/{id}")
    public String xoa(@PathVariable Long id) {
        studentService.deleteById(id);
        return "redirect:/students";
    }
}

package phattrienungdungvoij2ee.KTGK.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import phattrienungdungvoij2ee.KTGK.entity.Role;
import phattrienungdungvoij2ee.KTGK.entity.Student;
import phattrienungdungvoij2ee.KTGK.repository.RoleRepository;
import phattrienungdungvoij2ee.KTGK.repository.StudentRepository;

@Controller
public class AuthController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Hiển thị trang đăng nhập
    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // Trả về file login.html
    }

    // Hiển thị trang đăng ký
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("student", new Student());
        return "register"; // Trả về file register.html
    }

    // Xử lý dữ liệu khi submit form đăng ký
    @PostMapping("/register")
    public String registerStudent(@ModelAttribute("student") Student student) {
        // Mã hóa mật khẩu trước khi lưu
        student.setPassword(passwordEncoder.encode(student.getPassword()));

        // Gán quyền mặc định là STUDENT
        Role studentRole = roleRepository.findByName("STUDENT")
                .orElseThrow(() -> new RuntimeException("Chưa khởi tạo Role STUDENT trong DB"));
        student.getRoles().add(studentRole);

        // Lưu vào bảng student
        studentRepository.save(student);

        // Chuyển hướng về trang đăng nhập kèm thông báo thành công
        return "redirect:/login?success";
    }
}
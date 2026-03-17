package phattrienungdungvoij2ee.KTGK.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import phattrienungdungvoij2ee.KTGK.entity.Course;
import phattrienungdungvoij2ee.KTGK.entity.Enrollment;
import phattrienungdungvoij2ee.KTGK.entity.Student;
import phattrienungdungvoij2ee.KTGK.repository.CourseRepository;
import phattrienungdungvoij2ee.KTGK.repository.EnrollmentRepository;
import phattrienungdungvoij2ee.KTGK.repository.StudentRepository;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/enroll") // Áp dụng cho mọi URL bắt đầu bằng /enroll
public class EnrollmentController {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentRepository studentRepository;

    // 1. Xử lý logic khi sinh viên bấm nút Enroll
    @PostMapping("/{courseId}")
    public String enrollCourse(@PathVariable("courseId") Long courseId, Principal principal) {
        // Lấy thông tin sinh viên đang đăng nhập thông qua Principal (chứa username)
        String username = principal.getName();
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên"));

        // Lấy thông tin học phần
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy học phần"));

        // Kiểm tra xem sinh viên đã đăng ký môn này chưa (tránh đăng ký trùng)
        boolean isAlreadyEnrolled = enrollmentRepository.existsByStudentAndCourse_Id(student, courseId);

        if (isAlreadyEnrolled) {
            // Nếu đã đăng ký rồi thì quay lại trang chủ kèm thông báo lỗi
            return "redirect:/home?error=already_enrolled";
        }

        // Tạo mới bản ghi Enrollment và lưu vào database [cite: 11]
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollDate(LocalDateTime.now()); // Lưu thời gian hiện tại [cite: 11]

        enrollmentRepository.save(enrollment);

        // Đăng ký thành công thì chuyển hướng về trang My Courses
        return "redirect:/enroll/my-courses?success=enrolled";
    }

    // 2. Hiển thị trang My Courses (Các học phần đã đăng ký)
    @GetMapping("/my-courses")
    public String showMyCourses(Model model, Principal principal) {
        // Lấy thông tin sinh viên đang đăng nhập
        String username = principal.getName();
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên"));

        // Truy vấn danh sách các đăng ký của sinh viên này
        List<Enrollment> enrollments = enrollmentRepository.findByStudent(student);

        // Gửi danh sách qua giao diện
        model.addAttribute("enrollments", enrollments);

        return "student/my-courses"; // Trả về file HTML giao diện
    }
}
package phattrienungdungvoij2ee.KTGK.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import phattrienungdungvoij2ee.KTGK.entity.Course;
import phattrienungdungvoij2ee.KTGK.repository.CourseRepository;

@Controller
public class HomeController {

    @Autowired
    private CourseRepository courseRepository;

    // Map cả 2 URL /home và /courses vào chung một hàm này
    @GetMapping({ "/home", "/courses", "/" })
    public String showHomePage(
            Model model,
            @RequestParam(defaultValue = "0") int page, // Trang hiện tại (mặc định là 0)
            @RequestParam(value = "keyword", required = false) String keyword // Từ khóa tìm kiếm
    ) {
        // Cấu hình phân trang: lấy trang hiện tại, mỗi trang 5 phần tử
        Pageable pageable = PageRequest.of(page, 5);
        Page<Course> coursePage;

        // Nếu có từ khóa tìm kiếm thì gọi hàm tìm kiếm, ngược lại lấy tất cả
        if (keyword != null && !keyword.isEmpty()) {
            coursePage = courseRepository.findByNameContainingIgnoreCase(keyword, pageable);
        } else {
            coursePage = courseRepository.findAll(pageable);
        }

        // Đẩy dữ liệu sang Thymeleaf
        model.addAttribute("coursePage", coursePage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", coursePage.getTotalPages());
        model.addAttribute("keyword", keyword); // Giữ lại từ khóa trên ô tìm kiếm

        return "home"; // Trả về file home.html
    }
}
package phattrienungdungvoij2ee.KTGK.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import phattrienungdungvoij2ee.KTGK.entity.Category;
import phattrienungdungvoij2ee.KTGK.entity.Course;
import phattrienungdungvoij2ee.KTGK.repository.CategoryRepository;
import phattrienungdungvoij2ee.KTGK.repository.CourseRepository;

import java.util.List;

@Controller
@RequestMapping("/admin/courses") // Áp dụng prefix /admin/courses cho toàn bộ Controller này
public class AdminCourseController {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    // 1. READ: Hiển thị danh sách học phần cho ADMIN quản lý
    @GetMapping
    public String listCourses(Model model) {
        List<Course> courses = courseRepository.findAll();
        model.addAttribute("courses", courses);
        return "admin/course-list"; // Trả về giao diện danh sách
    }

    // 2. CREATE: Hiển thị form thêm học phần [cite: 21]
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("course", new Course());
        // Lấy danh sách danh mục để đổ vào thẻ <select>
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/course-form";
    }

    // Xử lý lưu học phần mới vào database [cite: 21]
    @PostMapping("/add")
    public String addCourse(@ModelAttribute("course") Course course) {
        courseRepository.save(course);
        return "redirect:/admin/courses?success=add";
    }

    // 3. UPDATE: Hiển thị form sửa học phần [cite: 22]
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy học phần Id: " + id));
        model.addAttribute("course", course);
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/course-form"; // Dùng chung form với chức năng Add
    }

    // Xử lý cập nhật học phần [cite: 22]
    @PostMapping("/edit/{id}")
    public String updateCourse(@PathVariable("id") Long id, @ModelAttribute("course") Course course) {
        course.setId(id); // Đảm bảo ID không bị thay đổi
        courseRepository.save(course);
        return "redirect:/admin/courses?success=update";
    }

    // 4. DELETE: Xử lý xóa học phần [cite: 23]
    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable("id") Long id) {
        courseRepository.deleteById(id);
        return "redirect:/admin/courses?success=delete";
    }
}
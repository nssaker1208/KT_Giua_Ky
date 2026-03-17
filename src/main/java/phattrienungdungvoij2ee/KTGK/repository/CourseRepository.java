package phattrienungdungvoij2ee.KTGK.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import phattrienungdungvoij2ee.KTGK.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
    // Tìm kiếm học phần có chứa từ khóa (không phân biệt hoa thường) và hỗ trợ phân
    // trang
    Page<Course> findByNameContainingIgnoreCase(String name, Pageable pageable);
}

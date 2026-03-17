package phattrienungdungvoij2ee.KTGK.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import phattrienungdungvoij2ee.KTGK.entity.Enrollment;
import phattrienungdungvoij2ee.KTGK.entity.Student;
import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    // Lấy danh sách các bản ghi đăng ký của một sinh viên cụ thể
    List<Enrollment> findByStudent(Student student);

    // Tùy chọn: Hàm kiểm tra xem sinh viên đã đăng ký môn học này chưa (tránh đăng
    // ký trùng)
    boolean existsByStudentAndCourse_Id(Student student, Long courseId);
}

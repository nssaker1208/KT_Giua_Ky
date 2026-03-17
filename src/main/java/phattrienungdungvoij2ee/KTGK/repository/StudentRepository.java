package phattrienungdungvoij2ee.KTGK.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import phattrienungdungvoij2ee.KTGK.entity.Student;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // Dùng cho Spring Security xác thực đăng nhập truyền thống
    Optional<Student> findByUsername(String username);

    // Dùng khi đăng nhập bằng Google (OAuth2) để kiểm tra email đã tồn tại chưa
    Optional<Student> findByEmail(String email);
}

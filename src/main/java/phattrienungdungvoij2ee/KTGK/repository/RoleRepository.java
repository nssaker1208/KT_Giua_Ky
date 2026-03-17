package phattrienungdungvoij2ee.KTGK.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import phattrienungdungvoij2ee.KTGK.entity.Role;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    // Dùng để lấy ra Role "STUDENT" gán cho người dùng mới đăng ký
    Optional<Role> findByName(String name);
}

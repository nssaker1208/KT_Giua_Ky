package phattrienungdungvoij2ee.KTGK;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import phattrienungdungvoij2ee.KTGK.entity.Role;
import phattrienungdungvoij2ee.KTGK.entity.Student;
import phattrienungdungvoij2ee.KTGK.repository.RoleRepository;
import phattrienungdungvoij2ee.KTGK.repository.StudentRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	// Đoạn code tự động chạy khi khởi động server
	@Bean
	public CommandLineRunner initAdmin(StudentRepository studentRepository, RoleRepository roleRepository,
			PasswordEncoder passwordEncoder) {
		return args -> {
			// 1. Đảm bảo chắc chắn có quyền ADMIN trong DB
			Role adminRole = roleRepository.findByName("ADMIN").orElse(null);
			if (adminRole == null) {
				adminRole = new Role();
				adminRole.setName("ADMIN");
				roleRepository.save(adminRole);
			}

			// 2. Tạo một tài khoản siêu quản trị viên (nếu chưa có)
			if (studentRepository.findByUsername("admin999").isEmpty()) {
				Student admin = new Student();
				admin.setUsername("admin999");
				admin.setPassword(passwordEncoder.encode("123456")); // Mật khẩu là 123456
				admin.setEmail("admin999@test.com");
				admin.getRoles().add(adminRole);
				studentRepository.save(admin);
				System.out.println("========== ĐÃ TẠO TÀI KHOẢN ADMIN: admin999 / Mật khẩu: 123456 ==========");
			}
		};
	}
}
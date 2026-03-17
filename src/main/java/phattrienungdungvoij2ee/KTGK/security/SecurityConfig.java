package phattrienungdungvoij2ee.KTGK.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Khai báo Bean mã hóa mật khẩu
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(CustomUserDetailsService customUserDetailsService) {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(customUserDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        // Cấu hình phân quyền theo đúng đề bài:
                        .requestMatchers("/admin/**").hasAuthority("ADMIN") // Chỉ ADMIN [cite: 33]
                        .requestMatchers("/enroll/**").hasAuthority("STUDENT") // Chỉ STUDENT [cite: 35]
                        .requestMatchers("/courses", "/home", "/register", "/login", "/css/**", "/js/**", "/images/**")
                        .permitAll() // Tất cả người dùng [cite: 34]
                        .anyRequest().authenticated())
                .formLogin(form -> form
                        .loginPage("/login") // Đường dẫn tới trang đăng nhập custom của chúng ta
                        .defaultSuccessUrl("/home", true) // Thành công chuyển tới /home
                        .permitAll())
                .oauth2Login(oauth2 -> oauth2
                        .loginPage("/login")
                        .defaultSuccessUrl("/home", true) // Thành công cũng chuyển tới /home
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/home")
                        .permitAll());

        return http.build();
    }
}
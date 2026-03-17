package phattrienungdungvoij2ee.KTGK.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long student_id; //

    @Column(nullable = false, unique = true)
    private String username; //

    @Column(nullable = false)
    private String password; //

    @Column(nullable = false, unique = true)
    private String email; //

    // Cấu hình bảng trung gian student_role
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "student_role", //
            joinColumns = @JoinColumn(name = "student_id"), //
            inverseJoinColumns = @JoinColumn(name = "role_id") //
    )
    private Set<Role> roles = new HashSet<>();
}

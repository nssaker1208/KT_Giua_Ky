package phattrienungdungvoij2ee.KTGK.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "course")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //

    @Column(nullable = false)
    private String name; //

    private String image; //

    private Integer credits; //

    private String lecturer; //

    // Liên kết với Category thông qua category_id
    @ManyToOne
    @JoinColumn(name = "category_id") //
    private Category category;
}

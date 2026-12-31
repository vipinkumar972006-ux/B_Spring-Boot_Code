package Spring_JDBC_Practice.Spring_JDBC.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "students_Details")
@Getter
@Setter
public class Student
{
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = true)
        private String name;

        @Column(nullable = true)
        private String email;

        @Column(nullable = true)
        private int age;
}
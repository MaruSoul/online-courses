package ua.opnu.labwork4.student.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import ua.opnu.labwork4.course.model.Course;
import ua.opnu.labwork4.enrollment.model.Enrollment;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Table(name = "students")
public class Student {

    @Getter
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Getter
    @Setter
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Getter
    @Setter
    @Column(unique = true, nullable = false)
    private String email;

    @Getter
    @Setter
    @Column(name = "registration_date", nullable = false)
    private LocalDate registrationDate;

    public Student() {}

    public Student(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.registrationDate = LocalDate.now();
    }

    @OneToMany(mappedBy = "student")
    private Set<Enrollment> enrollments;

    @Getter
    @JsonIgnore
    @ManyToMany(mappedBy = "students")
    private Set<Course> courses;
}

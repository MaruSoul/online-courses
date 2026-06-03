package ua.opnu.labwork4.instructor.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import ua.opnu.labwork4.course.model.Course;

import java.util.Set;

@Entity
@Table(name = "instructors")
public class Instructor {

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
    @Column(unique = true, nullable = false, length = 50)
    private String email;

    @Getter
    @Setter
    private String specialization;

    public Instructor() {}

    public Instructor(String firstName, String lastName, String email, String specialization) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.specialization = specialization;
    }

    @Getter
    @OneToMany(mappedBy = "instructor")
    @JsonManagedReference
    private Set<Course> courses;
}

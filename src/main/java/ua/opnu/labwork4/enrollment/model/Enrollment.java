package ua.opnu.labwork4.enrollment.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import ua.opnu.labwork4.course.model.Course;
import ua.opnu.labwork4.enrollment.enums.EnrollmentStatus;
import ua.opnu.labwork4.student.model.Student;

import java.time.LocalDate;

@Entity
@Table(name = "enrollments")
public class Enrollment {
    // id: Long, enrollmentDate: LocalDate, status: Enum
    @Setter
    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    @Column(name = "enrollment_date", nullable = false)
    private LocalDate enrollmentDate;

    @Getter
    @Setter
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EnrollmentStatus status;

    public Enrollment() {
    }

    public Enrollment(EnrollmentStatus status) {
        this.enrollmentDate = LocalDate.now();
        this.status = status;
    }

    @Setter
    @Getter
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @Getter
    @Setter
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
}

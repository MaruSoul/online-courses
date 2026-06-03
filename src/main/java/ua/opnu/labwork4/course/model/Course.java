package ua.opnu.labwork4.course.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import ua.opnu.labwork4.enrollment.model.Enrollment;
import ua.opnu.labwork4.instructor.model.Instructor;
import ua.opnu.labwork4.student.model.Student;
import ua.opnu.labwork4.module.model.Module;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Table(name = "courses")
public class Course {
    // id: Long, title: String, description: Text, level: String, createdDate: LocalDate
    @Getter
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    @Column(nullable = false)
    private String title;

    @Getter
    @Setter
    @Column(columnDefinition = "TEXT")
    private String description;

    @Getter
    @Setter
    @Column(nullable = false)
    private String level;

    @Getter
    @Setter
    @Column(name = "created_date", nullable = false)
    private LocalDate createdDate;

    public Course() {
    }

    public Course(String title, String description, String level) {
        this.title = title;
        this.description = description;
        this.level = level;
        this.createdDate = LocalDate.now();
    }

    @Setter
    @Getter
    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructor instructor;

    @Getter
    @OneToMany(mappedBy = "course")
    private Set<Enrollment> enrollments;

    @Getter
    @JsonIgnore
    @ManyToMany
    @JoinTable(
            name = "courses_students",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id")
    )
    private  Set<Student> students;

    @Getter
    @JsonIgnore
    @ManyToMany
    @JoinTable(
            name = "courses_modules",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "module_id")
    )
    private  Set<Module> modules;

    public void addModule(Module module) {
        this.modules.add(module);
    }
}

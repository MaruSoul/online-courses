package ua.opnu.labwork4.module.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import ua.opnu.labwork4.course.model.Course;

import java.util.Set;

@Entity
@Table(name = "modules")
public class Module {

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
    @Column(name = "duration_hours", nullable = false)
    private Integer durationHours;

    public Module() {}

    public Module(String title, String description, Integer durationHours) {
        this.title = title;
        this.description = description;
        this.durationHours = durationHours;
    }

    @Getter
    @JsonIgnore
    @ManyToMany(mappedBy = "modules")
    private Set<Course> courses;

    public void addCourse(Course course) {
        courses.add(course);
    }
}

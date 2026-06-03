package ua.opnu.labwork4.course.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.opnu.labwork4.course.model.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
}

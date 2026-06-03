package ua.opnu.labwork4.enrollment.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.opnu.labwork4.enrollment.enums.EnrollmentStatus;
import ua.opnu.labwork4.enrollment.model.Enrollment;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    boolean existsByStudentIdAndCourseIdAndStatus(Long studentId, Long courseId, EnrollmentStatus status);
    List<Enrollment> findByStudentId(Long studentId);
    List<Enrollment> findByCourseId(Long courseId);
    boolean existsByStudentIdAndStatus(Long studentId, EnrollmentStatus status);
    boolean existsByCourseIdAndStatus(Long courseId, EnrollmentStatus status);
}

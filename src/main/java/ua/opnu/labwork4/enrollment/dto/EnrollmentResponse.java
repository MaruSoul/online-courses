package ua.opnu.labwork4.enrollment.dto;

import ua.opnu.labwork4.enrollment.enums.EnrollmentStatus;
import ua.opnu.labwork4.enrollment.model.Enrollment;

import java.time.LocalDate;

public record EnrollmentResponse(
        Long id,
        LocalDate enrollmentDate,
        EnrollmentStatus status,
        Long studentId,
        Long courseId
) {
    public static EnrollmentResponse from(Enrollment enrollment) {
        return new EnrollmentResponse(
                enrollment.getId(),
                enrollment.getEnrollmentDate(),
                enrollment.getStatus(),
                enrollment.getStudent() != null ? enrollment.getStudent().getId() : null,
                enrollment.getCourse() != null ? enrollment.getCourse().getId() : null
        );
    }
}

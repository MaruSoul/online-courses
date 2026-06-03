package ua.opnu.labwork4.enrollment.dto;

import jakarta.validation.constraints.NotNull;
import ua.opnu.labwork4.enrollment.enums.EnrollmentStatus;

import java.time.LocalDate;

public record EnrollmentCreateRequest(

        @NotNull(message = "Student id is required")
        Long studentId,

        @NotNull(message = "Course id is required")
        Long courseId,

        @NotNull(message = "Enrollment date is required")
        LocalDate enrollmentDate,

        @NotNull(message = "Status is required")
        EnrollmentStatus status
) {}

package ua.opnu.labwork4.enrollment.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import ua.opnu.labwork4.enrollment.enums.EnrollmentStatus;

import java.time.LocalDate;

@Schema(description = "Дані для запису студента на курс")
public record EnrollmentCreateRequest(

        @Schema(description = "ID студента, якого записують на курс", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Student id is required")
        Long studentId,

        @Schema(description = "ID курсу, на який записують студента", example = "3", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Course id is required")
        Long courseId,

        @Schema(description = "Дата запису на курс", example = "2024-09-01", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Enrollment date is required")
        LocalDate enrollmentDate,

        @Schema(description = "Початковий статус запису (PENDING, ACTIVE, COMPLETED, CANCELLED)", example = "PENDING", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Status is required")
        EnrollmentStatus status
) {}

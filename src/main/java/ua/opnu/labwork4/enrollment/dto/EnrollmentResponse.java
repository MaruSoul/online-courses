package ua.opnu.labwork4.enrollment.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import ua.opnu.labwork4.enrollment.enums.EnrollmentStatus;
import ua.opnu.labwork4.enrollment.model.Enrollment;

import java.time.LocalDate;

@Schema(description = "Інформація про запис студента на курс")
public record EnrollmentResponse(

        @Schema(description = "Унікальний ідентифікатор запису", example = "1")
        Long id,

        @Schema(description = "Дата запису на курс", example = "2024-09-01")
        LocalDate enrollmentDate,

        @Schema(description = "Поточний статус запису", example = "ACTIVE")
        EnrollmentStatus status,

        @Schema(description = "ID студента", example = "1")
        Long studentId,

        @Schema(description = "ID курсу", example = "3")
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

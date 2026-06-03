package ua.opnu.labwork4.enrollment.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import ua.opnu.labwork4.enrollment.enums.EnrollmentStatus;

import java.time.LocalDate;

@Schema(description = "Дані для повного оновлення запису на курс")
public record EnrollmentUpdateRequest(

        @Schema(description = "Нова дата запису на курс", example = "2024-10-01", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Enrollment date is required")
        LocalDate enrollmentDate,

        @Schema(description = "Новий статус запису (PENDING, ACTIVE, COMPLETED, CANCELLED)", example = "ACTIVE", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Status is required")
        EnrollmentStatus status
) {}

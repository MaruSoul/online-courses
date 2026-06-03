package ua.opnu.labwork4.enrollment.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import ua.opnu.labwork4.enrollment.enums.EnrollmentStatus;

@Schema(description = "Дані для оновлення статусу запису на курс")
public record EnrollmentStatusUpdateRequest(

        @Schema(description = "Новий статус запису (PENDING, ACTIVE, COMPLETED, CANCELLED)", example = "COMPLETED", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Status is required")
        EnrollmentStatus status
) {}

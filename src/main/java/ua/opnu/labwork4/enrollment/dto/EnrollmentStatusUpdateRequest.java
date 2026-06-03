package ua.opnu.labwork4.enrollment.dto;

import jakarta.validation.constraints.NotNull;
import ua.opnu.labwork4.enrollment.enums.EnrollmentStatus;

public record EnrollmentStatusUpdateRequest(

        @NotNull(message = "Status is required")
        EnrollmentStatus status
) {}

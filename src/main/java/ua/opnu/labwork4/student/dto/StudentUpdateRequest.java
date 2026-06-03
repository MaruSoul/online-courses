package ua.opnu.labwork4.student.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Schema(description = "Дані для оновлення інформації про студента")
public record StudentUpdateRequest(

        @Schema(description = "Нове ім'я студента", example = "Іван", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "First name is required")
        @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
        String firstName,

        @Schema(description = "Нове прізвище студента", example = "Петренко", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Last name is required")
        @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
        String lastName,

        @Schema(description = "Новий email студента (унікальний в системі)", example = "petrenko@op.edu.ua", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        @Size(max = 100, message = "Email must be at most 100 characters")
        String email,

        @Schema(description = "Дата реєстрації студента в системі", example = "2024-09-01", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Registration date is required")
        LocalDate registrationDate
) {}

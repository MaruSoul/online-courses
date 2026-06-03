package ua.opnu.labwork4.instructor.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Дані для оновлення інформації про викладача")
public record InstructorUpdateRequest(

        @Schema(description = "Нове ім'я викладача", example = "Олена", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "First name is required")
        @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
        String firstName,

        @Schema(description = "Нове прізвище викладача", example = "Коваленко", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Last name is required")
        @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
        String lastName,

        @Schema(description = "Новий email викладача (унікальний в системі)", example = "kovalenko@op.edu.ua", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        @Size(max = 100, message = "Email must be at most 100 characters")
        String email,

        @Schema(description = "Нова спеціалізація викладача", example = "Backend Development (Java, Spring)", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Specialization is required")
        @Size(min = 2, max = 150, message = "Specialization must be between 2 and 150 characters")
        String specialization
) {}

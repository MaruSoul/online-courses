package ua.opnu.labwork4.course.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import ua.opnu.labwork4.course.enums.CourseLevel;

import java.time.LocalDate;

@Schema(description = "Дані для оновлення інформації про курс")
public record CourseUpdateRequest(

        @Schema(description = "Нова назва курсу", example = "Spring Boot для початківців", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Title is required")
        @Size(min = 2, max = 150, message = "Title must be between 2 and 150 characters")
        String title,

        @Schema(description = "Новий опис курсу", example = "Практичний курс з розробки REST API на Spring Boot з нуля", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Description is required")
        @Size(min = 10, max = 2000, message = "Description must be between 10 and 2000 characters")
        String description,

        @Schema(description = "Новий рівень складності курсу (BEGINNER, INTERMEDIATE, ADVANCED)", example = "INTERMEDIATE", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Level is required")
        CourseLevel level,

        @Schema(description = "Дата створення курсу", example = "2024-09-01", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Created date is required")
        LocalDate createdDate
) {}

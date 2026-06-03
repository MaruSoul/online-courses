package ua.opnu.labwork4.module.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Дані для оновлення навчального модуля")
public record ModuleUpdateRequest(

        @Schema(description = "Нова назва модуля", example = "Вступ до Spring MVC", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Title is required")
        @Size(min = 2, max = 150, message = "Title must be between 2 and 150 characters")
        String title,

        @Schema(description = "Новий опис модуля", example = "Основи архітектури MVC, обробка HTTP-запитів, анотації @Controller та @RequestMapping", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Description is required")
        @Size(min = 10, max = 2000, message = "Description must be between 10 and 2000 characters")
        String description,

        @Schema(description = "Нова тривалість модуля в годинах (мінімум 1)", example = "10", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Duration hours is required")
        @Min(value = 1, message = "Duration hours must be a positive number")
        Integer durationHours
) {}

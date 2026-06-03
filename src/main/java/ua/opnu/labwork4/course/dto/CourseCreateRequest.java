package ua.opnu.labwork4.course.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import ua.opnu.labwork4.course.enums.CourseLevel;

import java.time.LocalDate;

public record CourseCreateRequest(

        @NotBlank(message = "Title is required")
        @Size(min = 2, max = 150, message = "Title must be between 2 and 150 characters")
        String title,

        @NotBlank(message = "Description is required")
        @Size(min = 10, max = 2000, message = "Description must be between 10 and 2000 characters")
        String description,

        @NotNull(message = "Level is required")
        CourseLevel level,

        @NotNull(message = "Created date is required")
        LocalDate createdDate
) {}

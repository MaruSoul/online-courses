package ua.opnu.labwork4.course.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import ua.opnu.labwork4.course.model.Course;

import java.time.LocalDate;

@Schema(description = "Інформація про курс")
public record CourseResponse(

        @Schema(description = "Унікальний ідентифікатор курсу", example = "1")
        Long id,

        @Schema(description = "Назва курсу", example = "Spring Boot для початківців")
        String title,

        @Schema(description = "Опис курсу", example = "Практичний курс з розробки REST API на Spring Boot з нуля")
        String description,

        @Schema(description = "Рівень складності курсу", example = "BEGINNER")
        String level,

        @Schema(description = "Дата створення курсу", example = "2024-09-01")
        LocalDate createdDate
) {
    public static CourseResponse from(Course course) {
        return new CourseResponse(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                course.getLevel(),
                course.getCreatedDate()
        );
    }
}

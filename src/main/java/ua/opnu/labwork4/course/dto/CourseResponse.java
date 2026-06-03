package ua.opnu.labwork4.course.dto;

import ua.opnu.labwork4.course.model.Course;

import java.time.LocalDate;

public record CourseResponse(
        Long id,
        String title,
        String description,
        String level,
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

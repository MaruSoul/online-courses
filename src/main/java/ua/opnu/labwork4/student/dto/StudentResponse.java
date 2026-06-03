package ua.opnu.labwork4.student.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import ua.opnu.labwork4.student.model.Student;

import java.time.LocalDate;

@Schema(description = "Профіль студента")
public record StudentResponse(

        @Schema(description = "Унікальний ідентифікатор студента", example = "1")
        Long id,

        @Schema(description = "Ім'я студента", example = "Іван")
        String firstName,

        @Schema(description = "Прізвище студента", example = "Петренко")
        String lastName,

        @Schema(description = "Електронна пошта студента", example = "petrenko@op.edu.ua")
        String email,

        @Schema(description = "Дата реєстрації студента в системі", example = "2024-09-01")
        LocalDate registrationDate
) {
    public static StudentResponse from(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getRegistrationDate()
        );
    }
}

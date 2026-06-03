package ua.opnu.labwork4.instructor.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import ua.opnu.labwork4.instructor.model.Instructor;

@Schema(description = "Профіль викладача")
public record InstructorResponse(

        @Schema(description = "Унікальний ідентифікатор викладача", example = "1")
        Long id,

        @Schema(description = "Ім'я викладача", example = "Олена")
        String firstName,

        @Schema(description = "Прізвище викладача", example = "Коваленко")
        String lastName,

        @Schema(description = "Електронна пошта викладача", example = "kovalenko@op.edu.ua")
        String email,

        @Schema(description = "Спеціалізація викладача", example = "Backend Development (Java, Spring)")
        String specialization
) {
    public static InstructorResponse from(Instructor instructor) {
        return new InstructorResponse(
                instructor.getId(),
                instructor.getFirstName(),
                instructor.getLastName(),
                instructor.getEmail(),
                instructor.getSpecialization()
        );
    }
}

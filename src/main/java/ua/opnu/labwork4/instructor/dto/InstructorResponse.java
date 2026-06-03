package ua.opnu.labwork4.instructor.dto;

import ua.opnu.labwork4.instructor.model.Instructor;

public record InstructorResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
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

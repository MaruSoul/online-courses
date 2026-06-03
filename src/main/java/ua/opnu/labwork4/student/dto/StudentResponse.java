package ua.opnu.labwork4.student.dto;

import ua.opnu.labwork4.student.model.Student;

import java.time.LocalDate;

public record StudentResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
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

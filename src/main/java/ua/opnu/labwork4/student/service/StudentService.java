package ua.opnu.labwork4.student.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.opnu.labwork4.course.dto.CourseResponse;
import ua.opnu.labwork4.enrollment.enums.EnrollmentStatus;
import ua.opnu.labwork4.enrollment.persistence.EnrollmentRepository;
import ua.opnu.labwork4.exception.ConflictOperationException;
import ua.opnu.labwork4.exception.DuplicateResourceException;
import ua.opnu.labwork4.exception.ResourceNotFoundException;
import ua.opnu.labwork4.student.dto.StudentCreateRequest;
import ua.opnu.labwork4.student.dto.StudentResponse;
import ua.opnu.labwork4.student.dto.StudentUpdateRequest;
import ua.opnu.labwork4.student.model.Student;
import ua.opnu.labwork4.student.persistence.StudentRepository;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository repository;
    private final EnrollmentRepository enrollmentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository, EnrollmentRepository enrollmentRepository) {
        this.repository = studentRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public StudentResponse create(StudentCreateRequest request) {
        // Бізнес-правило: унікальність email
        if (repository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Student with email '" + request.email() + "' already exists");
        }

        Student student = new Student(request.firstName(), request.lastName(), request.email());
        student.setRegistrationDate(request.registrationDate());
        return StudentResponse.from(repository.save(student));
    }

    public List<StudentResponse> getAll() {
        return repository.findAll().stream()
                .map(StudentResponse::from)
                .collect(Collectors.toList());
    }

    public StudentResponse getById(Long id) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));
        return StudentResponse.from(student);
    }

    public StudentResponse update(Long id, StudentUpdateRequest request) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));

        // Бізнес-правило: унікальність email при оновленні
        if (repository.existsByEmailAndIdNot(request.email(), id)) {
            throw new DuplicateResourceException("Student with email '" + request.email() + "' already exists");
        }

        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setEmail(request.email());
        student.setRegistrationDate(request.registrationDate());
        return StudentResponse.from(repository.save(student));
    }

    public void delete(Long id) {
        repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));

        // Бізнес-правило: не можна видалити студента з активними записами
        if (enrollmentRepository.existsByStudentIdAndStatus(id, EnrollmentStatus.ACTIVE)) {
            throw new ConflictOperationException("Cannot delete student with active enrollments");
        }

        repository.deleteById(id);
    }

    public Set<CourseResponse> getCoursesByStudent(Long id) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));
        return student.getCourses().stream()
                .map(CourseResponse::from)
                .collect(Collectors.toSet());
    }
}

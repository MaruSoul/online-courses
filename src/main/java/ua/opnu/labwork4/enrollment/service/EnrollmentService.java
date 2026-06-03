package ua.opnu.labwork4.enrollment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.opnu.labwork4.course.model.Course;
import ua.opnu.labwork4.course.persistence.CourseRepository;
import ua.opnu.labwork4.enrollment.dto.EnrollmentCreateRequest;
import ua.opnu.labwork4.enrollment.dto.EnrollmentResponse;
import ua.opnu.labwork4.enrollment.dto.EnrollmentStatusUpdateRequest;
import ua.opnu.labwork4.enrollment.dto.EnrollmentUpdateRequest;
import ua.opnu.labwork4.enrollment.model.Enrollment;
import ua.opnu.labwork4.enrollment.persistence.EnrollmentRepository;
import ua.opnu.labwork4.exception.ConflictOperationException;
import ua.opnu.labwork4.exception.ResourceNotFoundException;
import ua.opnu.labwork4.student.model.Student;
import ua.opnu.labwork4.student.persistence.StudentRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    @Autowired
    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                              CourseRepository courseRepository,
                              StudentRepository studentRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    public EnrollmentResponse create(EnrollmentCreateRequest request) {
        // Бізнес-правило: перевірка існування студента та курсу
        Student student = studentRepository.findById(request.studentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student", request.studentId()));
        Course course = courseRepository.findById(request.courseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course", request.courseId()));

        // Бізнес-правило: заборона дублікатів — активний enrollment для тієї ж пари
        if (enrollmentRepository.existsByStudentIdAndCourseIdAndStatus(
                request.studentId(), request.courseId(), request.status())) {
            throw new ConflictOperationException(
                    "Enrollment for student " + request.studentId() +
                    " and course " + request.courseId() +
                    " with status " + request.status() + " already exists");
        }

        Enrollment enrollment = new Enrollment(request.status());
        enrollment.setEnrollmentDate(request.enrollmentDate());
        enrollment.setStudent(student);
        enrollment.setCourse(course);

        return EnrollmentResponse.from(enrollmentRepository.save(enrollment));
    }

    public List<EnrollmentResponse> getAll() {
        return enrollmentRepository.findAll().stream()
                .map(EnrollmentResponse::from)
                .collect(Collectors.toList());
    }

    public EnrollmentResponse getById(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment", id));
        return EnrollmentResponse.from(enrollment);
    }

    public EnrollmentResponse update(Long id, EnrollmentUpdateRequest request) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment", id));

        enrollment.setEnrollmentDate(request.enrollmentDate());
        enrollment.setStatus(request.status());
        return EnrollmentResponse.from(enrollmentRepository.save(enrollment));
    }

    public EnrollmentResponse updateStatus(Long id, EnrollmentStatusUpdateRequest request) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment", id));

        enrollment.setStatus(request.status());
        return EnrollmentResponse.from(enrollmentRepository.save(enrollment));
    }

    public void delete(Long id) {
        enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment", id));
        enrollmentRepository.deleteById(id);
    }

    public List<EnrollmentResponse> getEnrollmentsByCourseId(Long courseId) {
        // Бізнес-правило: перевірка існування курсу
        courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course", courseId));
        return enrollmentRepository.findByCourseId(courseId).stream()
                .map(EnrollmentResponse::from)
                .collect(Collectors.toList());
    }
}

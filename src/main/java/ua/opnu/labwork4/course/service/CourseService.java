package ua.opnu.labwork4.course.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.opnu.labwork4.course.dto.CourseCreateRequest;
import ua.opnu.labwork4.course.dto.CourseResponse;
import ua.opnu.labwork4.course.dto.CourseUpdateRequest;
import ua.opnu.labwork4.course.model.Course;
import ua.opnu.labwork4.course.persistence.CourseRepository;
import ua.opnu.labwork4.enrollment.enums.EnrollmentStatus;
import ua.opnu.labwork4.enrollment.persistence.EnrollmentRepository;
import ua.opnu.labwork4.exception.ConflictOperationException;
import ua.opnu.labwork4.exception.ResourceNotFoundException;
import ua.opnu.labwork4.instructor.model.Instructor;
import ua.opnu.labwork4.instructor.persistence.InstructorRepository;
import ua.opnu.labwork4.student.dto.StudentResponse;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;
    private final EnrollmentRepository enrollmentRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository,
                         InstructorRepository instructorRepository,
                         EnrollmentRepository enrollmentRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public CourseResponse create(CourseCreateRequest request) {
        Course course = new Course(request.title(), request.description(), request.level().name());
        course.setCreatedDate(request.createdDate());
        return CourseResponse.from(courseRepository.save(course));
    }

    public List<CourseResponse> getAll() {
        return courseRepository.findAll().stream()
                .map(CourseResponse::from)
                .collect(Collectors.toList());
    }

    public CourseResponse getById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));
        return CourseResponse.from(course);
    }

    public CourseResponse update(Long id, CourseUpdateRequest request) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));

        course.setTitle(request.title());
        course.setDescription(request.description());
        course.setLevel(request.level().name());
        course.setCreatedDate(request.createdDate());
        return CourseResponse.from(courseRepository.save(course));
    }

    public void delete(Long id) {
        courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));

        // Бізнес-правило: не можна видалити курс з активними enrollment
        if (enrollmentRepository.existsByCourseIdAndStatus(id, EnrollmentStatus.ACTIVE)) {
            throw new ConflictOperationException("Cannot delete course with active enrollments");
        }

        courseRepository.deleteById(id);
    }

    public List<CourseResponse> getCoursesByInstructorId(Long instructorId) {
        // Бізнес-правило: перевірка існування інструктора
        Instructor instructor = instructorRepository.findById(instructorId)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor", instructorId));
        return instructor.getCourses().stream()
                .map(CourseResponse::from)
                .collect(Collectors.toList());
    }

    public Set<StudentResponse> getStudents(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));
        return course.getStudents().stream()
                .map(StudentResponse::from)
                .collect(Collectors.toSet());
    }
}

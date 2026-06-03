package ua.opnu.labwork4.instructor.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.opnu.labwork4.course.model.Course;
import ua.opnu.labwork4.course.persistence.CourseRepository;
import ua.opnu.labwork4.exception.ConflictOperationException;
import ua.opnu.labwork4.exception.DuplicateResourceException;
import ua.opnu.labwork4.exception.ResourceNotFoundException;
import ua.opnu.labwork4.instructor.dto.InstructorCreateRequest;
import ua.opnu.labwork4.instructor.dto.InstructorResponse;
import ua.opnu.labwork4.instructor.dto.InstructorUpdateRequest;
import ua.opnu.labwork4.instructor.model.Instructor;
import ua.opnu.labwork4.instructor.persistence.InstructorRepository;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class InstructorService {
    private final InstructorRepository instructorRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public InstructorService(InstructorRepository instructorRepository, CourseRepository courseRepository) {
        this.instructorRepository = instructorRepository;
        this.courseRepository = courseRepository;
    }

    public InstructorResponse create(InstructorCreateRequest request) {
        // Бізнес-правило: унікальність email
        if (instructorRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Instructor with email '" + request.email() + "' already exists");
        }

        Instructor instructor = new Instructor(
                request.firstName(),
                request.lastName(),
                request.email(),
                request.specialization()
        );
        return InstructorResponse.from(instructorRepository.save(instructor));
    }

    public List<InstructorResponse> getAll() {
        return instructorRepository.findAll().stream()
                .map(InstructorResponse::from)
                .collect(Collectors.toList());
    }

    public InstructorResponse getById(Long id) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor", id));
        return InstructorResponse.from(instructor);
    }

    public InstructorResponse update(Long id, InstructorUpdateRequest request) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor", id));

        // Бізнес-правило: унікальність email при оновленні
        if (instructorRepository.existsByEmailAndIdNot(request.email(), id)) {
            throw new DuplicateResourceException("Instructor with email '" + request.email() + "' already exists");
        }

        instructor.setFirstName(request.firstName());
        instructor.setLastName(request.lastName());
        instructor.setEmail(request.email());
        instructor.setSpecialization(request.specialization());
        return InstructorResponse.from(instructorRepository.save(instructor));
    }

    public void delete(Long id) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor", id));

        // Бізнес-правило: не можна видалити інструктора якщо є призначені курси
        if (instructor.getCourses() != null && !instructor.getCourses().isEmpty()) {
            throw new ConflictOperationException("Cannot delete instructor with assigned courses");
        }

        instructorRepository.deleteById(id);
    }

    public Set<Course> getCourses(Long id) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor", id));
        return instructor.getCourses();
    }

    public Course addCourseToInstructor(Long instructorId, Long courseId) {
        Instructor instructor = instructorRepository.findById(instructorId)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor", instructorId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course", courseId));

        course.setInstructor(instructor);
        return courseRepository.save(course);
    }
}

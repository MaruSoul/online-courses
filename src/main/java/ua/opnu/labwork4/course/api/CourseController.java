package ua.opnu.labwork4.course.api;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.course.dto.CourseCreateRequest;
import ua.opnu.labwork4.course.dto.CourseResponse;
import ua.opnu.labwork4.course.dto.CourseUpdateRequest;
import ua.opnu.labwork4.course.service.CourseService;

import java.util.List;

@RestController
@RequestMapping(CourseController.BASE_PATH)
public class CourseController {

    public static final String BASE_PATH = "/courses";

    private final CourseService service;

    @Autowired
    public CourseController(CourseService courseService) {
        this.service = courseService;
    }

    @GetMapping
    public List<CourseResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<CourseResponse> create(@Valid @RequestBody CourseCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody CourseUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/instructor/{instructorId}")
    public ResponseEntity<?> getCoursesByInstructor(@PathVariable Long instructorId) {
        return ResponseEntity.ok(service.getCoursesByInstructorId(instructorId));
    }

    @GetMapping("/{id}/students")
    public ResponseEntity<?> getCourseStudents(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStudents(id));
    }
}

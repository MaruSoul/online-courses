package ua.opnu.labwork4.instructor.api;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.instructor.dto.InstructorCreateRequest;
import ua.opnu.labwork4.instructor.dto.InstructorResponse;
import ua.opnu.labwork4.instructor.dto.InstructorUpdateRequest;
import ua.opnu.labwork4.instructor.service.InstructorService;

import java.util.List;

@RestController
@RequestMapping(InstructorController.BASE_PATH)
public class InstructorController {

    public static final String BASE_PATH = "/instructors";

    private final InstructorService service;

    @Autowired
    public InstructorController(InstructorService instructorService) {
        this.service = instructorService;
    }

    @GetMapping
    public List<InstructorResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<InstructorResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<InstructorResponse> create(@Valid @RequestBody InstructorCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InstructorResponse> update(@PathVariable Long id,
                                                      @Valid @RequestBody InstructorUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/courses")
    public ResponseEntity<?> getInstructorCourses(@PathVariable Long id) {
        return ResponseEntity.ok(service.getCourses(id));
    }

    @PostMapping("/{id}/courses/{courseId}")
    public ResponseEntity<?> addCourseToInstructor(@PathVariable Long id, @PathVariable Long courseId) {
        return ResponseEntity.ok(service.addCourseToInstructor(id, courseId));
    }
}

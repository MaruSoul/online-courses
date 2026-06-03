package ua.opnu.labwork4.student.api;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.student.dto.StudentCreateRequest;
import ua.opnu.labwork4.student.dto.StudentResponse;
import ua.opnu.labwork4.student.dto.StudentUpdateRequest;
import ua.opnu.labwork4.student.service.StudentService;

import java.util.List;

@RestController
@RequestMapping(StudentController.BASE_PATH)
public class StudentController {

    public static final String BASE_PATH = "/students";
    private final StudentService service;

    @Autowired
    public StudentController(StudentService studentService) {
        this.service = studentService;
    }

    @GetMapping
    public List<StudentResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<StudentResponse> create(@Valid @RequestBody StudentCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> update(@PathVariable Long id,
                                                   @Valid @RequestBody StudentUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/courses")
    public ResponseEntity<?> getStudentCourses(@PathVariable Long id) {
        return ResponseEntity.ok(service.getCoursesByStudent(id));
    }
}

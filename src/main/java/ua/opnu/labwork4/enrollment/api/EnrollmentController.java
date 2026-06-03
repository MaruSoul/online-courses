package ua.opnu.labwork4.enrollment.api;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.enrollment.dto.EnrollmentCreateRequest;
import ua.opnu.labwork4.enrollment.dto.EnrollmentResponse;
import ua.opnu.labwork4.enrollment.dto.EnrollmentStatusUpdateRequest;
import ua.opnu.labwork4.enrollment.dto.EnrollmentUpdateRequest;
import ua.opnu.labwork4.enrollment.service.EnrollmentService;

import java.util.List;

@RestController
@RequestMapping(EnrollmentController.BASE_PATH)
public class EnrollmentController {

    public static final String BASE_PATH = "/enrollments";

    private final EnrollmentService service;

    @Autowired
    public EnrollmentController(EnrollmentService enrollmentService) {
        this.service = enrollmentService;
    }

    @GetMapping
    public List<EnrollmentResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<EnrollmentResponse> create(@Valid @RequestBody EnrollmentCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EnrollmentResponse> update(@PathVariable Long id,
                                                      @Valid @RequestBody EnrollmentUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<EnrollmentResponse> updateStatus(@PathVariable Long id,
                                                            @Valid @RequestBody EnrollmentStatusUpdateRequest request) {
        return ResponseEntity.ok(service.updateStatus(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/courses/{courseId}/enrollments")
    public ResponseEntity<?> getEnrollmentsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(service.getEnrollmentsByCourseId(courseId));
    }
}

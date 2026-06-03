package ua.opnu.labwork4.analytics.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    @GetMapping("/courses/count")
    public ResponseEntity<String> getCoursesCount() {
        return ResponseEntity.ok("GET /analytics/courses/count OK");
    }

    @GetMapping("/students/count")
    public ResponseEntity<String> getStudentsCount() {
        return ResponseEntity.ok("GET /analytics/students/count OK");
    }

    @GetMapping("/enrollments/active")
    public ResponseEntity<String> getActiveEnrollments() {
        return ResponseEntity.ok("GET /analytics/enrollments/active OK");
    }

    @GetMapping("/courses/popular")
    public ResponseEntity<String> getPopularCourses() {
        return ResponseEntity.ok("GET /analytics/courses/popular OK");
    }

    @GetMapping("/instructors/workload")
    public ResponseEntity<String> getInstructorsWorkload() {
        return ResponseEntity.ok("GET /analytics/instructors/workload OK");
    }
}
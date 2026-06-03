package ua.opnu.labwork4.search.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/search")
public class SearchController {

    @GetMapping("/courses")
    public ResponseEntity<String> searchCourses(@RequestParam String query) {
        return ResponseEntity.ok("GET /search/courses?query=" + query + " OK");
    }

    @GetMapping("/students")
    public ResponseEntity<String> searchStudents(@RequestParam String query) {
        return ResponseEntity.ok("GET /search/students?query=" + query + " OK");
    }

    @GetMapping("/instructors")
    public ResponseEntity<String> searchInstructors(@RequestParam String query) {
        return ResponseEntity.ok("GET /search/instructors?query=" + query + " OK");
    }
}
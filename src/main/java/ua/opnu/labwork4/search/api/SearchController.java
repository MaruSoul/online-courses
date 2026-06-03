package ua.opnu.labwork4.search.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/search")
@Tag(name = "Повнотекстовий пошук", description = "Пошук курсів, студентів та викладачів за текстовим запитом (поки що заглушка)")
public class SearchController {

    @GetMapping("/courses")
    @Operation(
            summary = "Пошук курсів",
            description = "Повнотекстовий пошук по назві та опису курсів (поки що заглушка)"
    )
    @ApiResponse(responseCode = "200", description = "Результати пошуку курсів успішно отримано")
    public ResponseEntity<String> searchCourses(
            @Parameter(description = "Пошуковий запит", example = "Java") @RequestParam String query) {
        return ResponseEntity.ok("GET /search/courses?query=" + query + " OK");
    }

    @GetMapping("/students")
    @Operation(
            summary = "Пошук студентів",
            description = "Повнотекстовий пошук по імені, прізвищу та email студентів (поки що заглушка)"
    )
    @ApiResponse(responseCode = "200", description = "Результати пошуку студентів успішно отримано")
    public ResponseEntity<String> searchStudents(
            @Parameter(description = "Пошуковий запит", example = "Петренко") @RequestParam String query) {
        return ResponseEntity.ok("GET /search/students?query=" + query + " OK");
    }

    @GetMapping("/instructors")
    @Operation(
            summary = "Пошук викладачів",
            description = "Повнотекстовий пошук по імені, прізвищу та спеціалізації викладачів (поки що заглушка)"
    )
    @ApiResponse(responseCode = "200", description = "Результати пошуку викладачів успішно отримано")
    public ResponseEntity<String> searchInstructors(
            @Parameter(description = "Пошуковий запит", example = "Backend") @RequestParam String query) {
        return ResponseEntity.ok("GET /search/instructors?query=" + query + " OK");
    }
}

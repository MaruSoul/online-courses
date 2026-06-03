package ua.opnu.labwork4.analytics.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analytics")
@Tag(name = "Аналітика", description = "Агреговані аналітичні показники платформи: кількість курсів, студентів, активні записи, рейтинги (поки що заглушка)")
public class AnalyticsController {

    @GetMapping("/courses/count")
    @Operation(
            summary = "Загальна кількість курсів",
            description = "Повертає загальну кількість курсів, зареєстрованих у системі (поки що заглушка)"
    )
    @ApiResponse(responseCode = "200", description = "Кількість курсів успішно отримано")
    public ResponseEntity<String> getCoursesCount() {
        return ResponseEntity.ok("GET /analytics/courses/count OK");
    }

    @GetMapping("/students/count")
    @Operation(
            summary = "Загальна кількість студентів",
            description = "Повертає загальну кількість зареєстрованих студентів у системі (поки що заглушка)"
    )
    @ApiResponse(responseCode = "200", description = "Кількість студентів успішно отримано")
    public ResponseEntity<String> getStudentsCount() {
        return ResponseEntity.ok("GET /analytics/students/count OK");
    }

    @GetMapping("/enrollments/active")
    @Operation(
            summary = "Кількість активних записів на курси",
            description = "Повертає кількість записів зі статусом ACTIVE (поки що заглушка)"
    )
    @ApiResponse(responseCode = "200", description = "Кількість активних записів успішно отримано")
    public ResponseEntity<String> getActiveEnrollments() {
        return ResponseEntity.ok("GET /analytics/enrollments/active OK");
    }

    @GetMapping("/courses/popular")
    @Operation(
            summary = "Найпопулярніші курси",
            description = "Повертає список курсів, відсортованих за кількістю записів студентів (від більшого до меншого) (поки що заглушка)"
    )
    @ApiResponse(responseCode = "200", description = "Список популярних курсів успішно отримано")
    public ResponseEntity<String> getPopularCourses() {
        return ResponseEntity.ok("GET /analytics/courses/popular OK");
    }

    @GetMapping("/instructors/workload")
    @Operation(
            summary = "Навантаження викладачів",
            description = "Повертає інформацію про кількість курсів та студентів на кожного викладача (поки що заглушка)"
    )
    @ApiResponse(responseCode = "200", description = "Дані про навантаження викладачів успішно отримано")
    public ResponseEntity<String> getInstructorsWorkload() {
        return ResponseEntity.ok("GET /analytics/instructors/workload OK");
    }
}

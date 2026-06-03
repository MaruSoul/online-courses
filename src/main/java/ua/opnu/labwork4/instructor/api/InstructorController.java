package ua.opnu.labwork4.instructor.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import ua.opnu.labwork4.course.dto.CourseResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.exception.ApiErrorResponse;
import ua.opnu.labwork4.instructor.dto.InstructorCreateRequest;
import ua.opnu.labwork4.instructor.dto.InstructorResponse;
import ua.opnu.labwork4.instructor.dto.InstructorUpdateRequest;
import ua.opnu.labwork4.instructor.service.InstructorService;

import java.util.List;

@RestController
@RequestMapping(InstructorController.BASE_PATH)
@Tag(name = "Управління викладачами", description = "Створення викладачів, оновлення їхніх даних, перегляд профілів та призначення курсів")
public class InstructorController {

    public static final String BASE_PATH = "/instructors";

    private final InstructorService service;

    @Autowired
    public InstructorController(InstructorService instructorService) {
        this.service = instructorService;
    }

    @GetMapping
    @Operation(summary = "Отримати список усіх викладачів", description = "Повертає список усіх викладачів, зареєстрованих у системі.")
    @ApiResponse(responseCode = "200", description = "Список викладачів успішно отримано")
    public List<InstructorResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати інформацію про викладача за ID", description = "Повертає детальну інформацію про викладача.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Профіль викладача знайдено",
                    content = @Content(schema = @Schema(implementation = InstructorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Викладача з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<InstructorResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    @Operation(summary = "Створити нового викладача", description = "Реєструє нового викладача в системі. Email повинен бути унікальним.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Викладача успішно створено",
                    content = @Content(schema = @Schema(implementation = InstructorResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Викладач із таким email вже існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<InstructorResponse> create(@Valid @RequestBody InstructorCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити дані викладача", description = "Дозволяє змінити ім'я, прізвище, email або спеціалізацію викладача. Новий email повинен бути унікальним.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Дані викладача успішно оновлено",
                    content = @Content(schema = @Schema(implementation = InstructorResponse.class))),
            @ApiResponse(responseCode = "400", description = "Невалідні вхідні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Викладача з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Новий email вже зайнятий іншим викладачем",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<InstructorResponse> update(@PathVariable Long id,
                                                      @Valid @RequestBody InstructorUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити викладача за ID", description = "Повністю видаляє профіль викладача. Усі курси цього викладача залишаться в системі без прив'язки до викладача.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Викладача успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Викладача з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/courses")
    @Operation(summary = "Отримати курси викладача", description = "Повертає список усіх курсів, які веде викладач.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Список курсів викладача успішно отримано",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = CourseResponse.class)))),
            @ApiResponse(responseCode = "404", description = "Викладача з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<?> getInstructorCourses(@PathVariable Long id) {
        return ResponseEntity.ok(service.getCourses(id));
    }

    @PostMapping("/{id}/courses/{courseId}")
    @Operation(summary = "Призначити курс викладачу", description = "Створює зв'язок між викладачем та курсом. Один курс може мати лише одного викладача.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Курс успішно призначено викладачу",
                    content = @Content(schema = @Schema(implementation = InstructorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Викладача або курс з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Курс вже призначено іншому викладачу",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<?> addCourseToInstructor(@PathVariable Long id, @PathVariable Long courseId) {
        return ResponseEntity.ok(service.addCourseToInstructor(id, courseId));
    }
}

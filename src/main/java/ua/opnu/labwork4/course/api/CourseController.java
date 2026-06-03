package ua.opnu.labwork4.course.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.course.dto.CourseCreateRequest;
import ua.opnu.labwork4.course.dto.CourseResponse;
import ua.opnu.labwork4.student.dto.StudentResponse;
import ua.opnu.labwork4.course.dto.CourseUpdateRequest;
import ua.opnu.labwork4.course.service.CourseService;
import ua.opnu.labwork4.exception.ApiErrorResponse;

import java.util.List;

@RestController
@RequestMapping(CourseController.BASE_PATH)
@Tag(name = "Управління курсами", description = "Створення курсів, редагування їхніх даних, перегляд студентів курсу та прив'язка до викладача")
public class CourseController {

    public static final String BASE_PATH = "/courses";

    private final CourseService service;

    @Autowired
    public CourseController(CourseService courseService) {
        this.service = courseService;
    }

    @GetMapping
    @Operation(summary = "Отримати список усіх курсів", description = "Повертає список усіх курсів, наявних у системі.")
    @ApiResponse(responseCode = "200", description = "Список курсів успішно отримано")
    public List<CourseResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати курс за ID", description = "Повертає детальну інформацію про курс.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Курс знайдено",
                    content = @Content(schema = @Schema(implementation = CourseResponse.class))),
            @ApiResponse(responseCode = "404", description = "Курс з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<CourseResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    @Operation(summary = "Створити новий курс", description = "Додає новий курс до системи. Назва курсу повинна бути унікальною.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Курс успішно створено",
                    content = @Content(schema = @Schema(implementation = CourseResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Курс із такою назвою вже існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<CourseResponse> create(@Valid @RequestBody CourseCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити курс", description = "Дозволяє змінити назву, опис, рівень або дату створення курсу.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Курс успішно оновлено",
                    content = @Content(schema = @Schema(implementation = CourseResponse.class))),
            @ApiResponse(responseCode = "400", description = "Невалідні вхідні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Курс з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Курс із такою назвою вже існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<CourseResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody CourseUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити курс за ID", description = "Повністю видаляє курс із системи разом з усіма записами студентів на нього.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Курс успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Курс з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/instructor/{instructorId}")
    @Operation(summary = "Отримати курси викладача", description = "Повертає список усіх курсів, які веде вказаний викладач.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Список курсів викладача успішно отримано",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = CourseResponse.class)))),
            @ApiResponse(responseCode = "404", description = "Викладача з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<?> getCoursesByInstructor(@PathVariable Long instructorId) {
        return ResponseEntity.ok(service.getCoursesByInstructorId(instructorId));
    }

    @GetMapping("/{id}/students")
    @Operation(summary = "Отримати студентів курсу", description = "Повертає список усіх студентів, записаних на вказаний курс.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Список студентів курсу успішно отримано",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = StudentResponse.class)))),
            @ApiResponse(responseCode = "404", description = "Курс з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<?> getCourseStudents(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStudents(id));
    }
}

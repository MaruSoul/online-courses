package ua.opnu.labwork4.student.api;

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
import ua.opnu.labwork4.student.dto.StudentCreateRequest;
import ua.opnu.labwork4.student.dto.StudentResponse;
import ua.opnu.labwork4.student.dto.StudentUpdateRequest;
import ua.opnu.labwork4.student.service.StudentService;

import java.util.List;

@RestController
@RequestMapping(StudentController.BASE_PATH)
@Tag(name = "Управління студентами", description = "Реєстрація студентів, оновлення їхніх даних, перегляд профілів та курсів студента")
public class StudentController {

    public static final String BASE_PATH = "/students";
    private final StudentService service;

    @Autowired
    public StudentController(StudentService studentService) {
        this.service = studentService;
    }

    @GetMapping
    @Operation(summary = "Отримати список усіх студентів", description = "Повертає список усіх зареєстрованих студентів.")
    @ApiResponse(responseCode = "200", description = "Список студентів успішно отримано")
    public List<StudentResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати профіль студента за ID", description = "Повертає детальну інформацію про студента.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Профіль студента знайдено",
                    content = @Content(schema = @Schema(implementation = StudentResponse.class))),
            @ApiResponse(responseCode = "404", description = "Студента з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<StudentResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    @Operation(summary = "Зареєструвати нового студента", description = "Створює новий запис студента. Email повинен бути унікальним у системі.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Студента успішно зареєстровано",
                    content = @Content(schema = @Schema(implementation = StudentResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Студент із таким email вже існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<StudentResponse> create(@Valid @RequestBody StudentCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити дані студента", description = "Дозволяє змінити ім'я, прізвище, email або дату реєстрації студента. Новий email повинен бути унікальним.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Дані студента успішно оновлено",
                    content = @Content(schema = @Schema(implementation = StudentResponse.class))),
            @ApiResponse(responseCode = "400", description = "Невалідні вхідні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Студента з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Новий email вже зайнятий іншим студентом",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<StudentResponse> update(@PathVariable Long id,
                                                   @Valid @RequestBody StudentUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити студента за ID", description = "Повністю видаляє картку студента та всі його записи на курси.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Студента успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Студента з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/courses")
    @Operation(summary = "Отримати курси студента", description = "Повертає список усіх курсів, на які записаний студент.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Список курсів студента успішно отримано",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = CourseResponse.class)))),
            @ApiResponse(responseCode = "404", description = "Студента з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<?> getStudentCourses(@PathVariable Long id) {
        return ResponseEntity.ok(service.getCoursesByStudent(id));
    }
}

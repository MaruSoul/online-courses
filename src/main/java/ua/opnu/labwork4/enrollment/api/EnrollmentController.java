package ua.opnu.labwork4.enrollment.api;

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
import ua.opnu.labwork4.enrollment.dto.EnrollmentCreateRequest;
import ua.opnu.labwork4.enrollment.dto.EnrollmentResponse;
import ua.opnu.labwork4.enrollment.dto.EnrollmentStatusUpdateRequest;
import ua.opnu.labwork4.enrollment.dto.EnrollmentUpdateRequest;
import ua.opnu.labwork4.enrollment.service.EnrollmentService;
import ua.opnu.labwork4.exception.ApiErrorResponse;

import java.util.List;

@RestController
@RequestMapping(EnrollmentController.BASE_PATH)
@Tag(name = "Управління записами на курси", description = "Запис студентів на курси, перегляд та зміна статусу записів, скасування запису")
public class EnrollmentController {

    public static final String BASE_PATH = "/enrollments";

    private final EnrollmentService service;

    @Autowired
    public EnrollmentController(EnrollmentService enrollmentService) {
        this.service = enrollmentService;
    }

    @GetMapping
    @Operation(summary = "Отримати список усіх записів", description = "Повертає список усіх записів студентів на курси в системі.")
    @ApiResponse(responseCode = "200", description = "Список записів успішно отримано")
    public List<EnrollmentResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати запис за ID", description = "Повертає детальну інформацію про конкретний запис студента на курс.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Запис знайдено",
                    content = @Content(schema = @Schema(implementation = EnrollmentResponse.class))),
            @ApiResponse(responseCode = "404", description = "Запис з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<EnrollmentResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    @Operation(summary = "Записати студента на курс", description = "Створює новий запис студента на курс. Студент не може бути записаний на один курс двічі.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Студента успішно записано на курс",
                    content = @Content(schema = @Schema(implementation = EnrollmentResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Студента або курс з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Студент вже записаний на цей курс",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<EnrollmentResponse> create(@Valid @RequestBody EnrollmentCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити запис на курс", description = "Дозволяє змінити дату запису та статус.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Запис успішно оновлено",
                    content = @Content(schema = @Schema(implementation = EnrollmentResponse.class))),
            @ApiResponse(responseCode = "400", description = "Невалідні вхідні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Запис з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<EnrollmentResponse> update(@PathVariable Long id,
                                                      @Valid @RequestBody EnrollmentUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Оновити статус запису", description = "Змінює лише статус запису. Допустимі переходи: PENDING → ACTIVE → COMPLETED або будь-який → CANCELLED.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Статус запису успішно оновлено",
                    content = @Content(schema = @Schema(implementation = EnrollmentResponse.class))),
            @ApiResponse(responseCode = "400", description = "Невалідний статус або недопустимий перехід",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Запис з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<EnrollmentResponse> updateStatus(@PathVariable Long id,
                                                            @Valid @RequestBody EnrollmentStatusUpdateRequest request) {
        return ResponseEntity.ok(service.updateStatus(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Скасувати запис на курс", description = "Повністю видаляє запис студента на курс із системи.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Запис успішно скасовано"),
            @ApiResponse(responseCode = "404", description = "Запис з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/courses/{courseId}/enrollments")
    @Operation(summary = "Отримати записи курсу", description = "Повертає список усіх записів студентів на вказаний курс.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Список записів курсу успішно отримано",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = EnrollmentResponse.class)))),
            @ApiResponse(responseCode = "404", description = "Курс з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<?> getEnrollmentsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(service.getEnrollmentsByCourseId(courseId));
    }
}

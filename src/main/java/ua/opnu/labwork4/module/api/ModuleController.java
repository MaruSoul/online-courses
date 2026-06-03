package ua.opnu.labwork4.module.api;

import io.swagger.v3.oas.annotations.Operation;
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
import ua.opnu.labwork4.exception.ApiErrorResponse;
import ua.opnu.labwork4.module.dto.ModuleCreateRequest;
import ua.opnu.labwork4.module.dto.ModuleResponse;
import ua.opnu.labwork4.module.dto.ModuleUpdateRequest;
import ua.opnu.labwork4.module.service.ModuleService;

import java.util.List;

@RestController
@RequestMapping(ModuleController.BASE_PATH)
@Tag(name = "Управління модулями", description = "Створення навчальних модулів, редагування їхнього змісту та прив'язка до курсів. Один модуль може входити до кількох курсів.")
public class ModuleController {

    public static final String BASE_PATH = "/modules";
    private final ModuleService service;

    @Autowired
    public ModuleController(ModuleService moduleService) {
        this.service = moduleService;
    }

    @GetMapping
    @Operation(summary = "Отримати список усіх модулів", description = "Повертає список усіх навчальних модулів у системі.")
    @ApiResponse(responseCode = "200", description = "Список модулів успішно отримано")
    public List<ModuleResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати модуль за ID", description = "Повертає детальну інформацію про навчальний модуль.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Модуль знайдено",
                    content = @Content(schema = @Schema(implementation = ModuleResponse.class))),
            @ApiResponse(responseCode = "404", description = "Модуль з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<ModuleResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    @Operation(summary = "Створити новий модуль", description = "Додає новий навчальний модуль до системи. Назва модуля повинна бути унікальною.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Модуль успішно створено",
                    content = @Content(schema = @Schema(implementation = ModuleResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Модуль із такою назвою вже існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<ModuleResponse> create(@Valid @RequestBody ModuleCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити модуль", description = "Дозволяє змінити назву, опис або тривалість модуля.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Модуль успішно оновлено",
                    content = @Content(schema = @Schema(implementation = ModuleResponse.class))),
            @ApiResponse(responseCode = "400", description = "Невалідні вхідні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Модуль з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Модуль із такою назвою вже існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<ModuleResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody ModuleUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити модуль за ID", description = "Повністю видаляє модуль із системи. Модуль буде від'єднано від усіх курсів, до яких він належав.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Модуль успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Модуль з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/courses/{id}/modules/{moduleId}")
    @Operation(summary = "Додати модуль до курсу", description = "Створює зв'язок між курсом та модулем (зв'язок Many-to-Many). Один модуль може входити до кількох курсів.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Модуль успішно додано до курсу",
                    content = @Content(schema = @Schema(implementation = ModuleResponse.class))),
            @ApiResponse(responseCode = "404", description = "Курс або модуль з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Модуль вже додано до цього курсу",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<ModuleResponse> addModuleToCourse(@PathVariable Long id, @PathVariable Long moduleId) {
        return ResponseEntity.ok(service.addModuleToCourse(id, moduleId));
    }

    @DeleteMapping("/courses/{courseId}/modules/{moduleId}")
    @Operation(summary = "Видалити модуль з курсу", description = "Від'єднує модуль від курсу. Сам модуль залишається в системі.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Модуль успішно видалено з курсу"),
            @ApiResponse(responseCode = "404", description = "Курс або модуль з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> removeModuleFromCourse(@PathVariable Long courseId, @PathVariable Long moduleId) {
        service.removeModuleFromCourse(courseId, moduleId);
        return ResponseEntity.noContent().build();
    }
}

package ua.opnu.labwork4.module.api;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.module.dto.ModuleCreateRequest;
import ua.opnu.labwork4.module.dto.ModuleResponse;
import ua.opnu.labwork4.module.dto.ModuleUpdateRequest;
import ua.opnu.labwork4.module.service.ModuleService;

import java.util.List;

@RestController
@RequestMapping(ModuleController.BASE_PATH)
public class ModuleController {

    public static final String BASE_PATH = "/modules";
    private final ModuleService service;

    @Autowired
    public ModuleController(ModuleService moduleService) {
        this.service = moduleService;
    }

    @GetMapping
    public List<ModuleResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ModuleResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<ModuleResponse> create(@Valid @RequestBody ModuleCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModuleResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody ModuleUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/courses/{id}/modules/{moduleId}")
    public ResponseEntity<ModuleResponse> addModuleToCourse(@PathVariable Long id, @PathVariable Long moduleId) {
        return ResponseEntity.ok(service.addModuleToCourse(id, moduleId));
    }

    @DeleteMapping("/courses/{courseId}/modules/{moduleId}")
    public ResponseEntity<Void> removeModuleFromCourse(@PathVariable Long courseId, @PathVariable Long moduleId) {
        service.removeModuleFromCourse(courseId, moduleId);
        return ResponseEntity.noContent().build();
    }
}

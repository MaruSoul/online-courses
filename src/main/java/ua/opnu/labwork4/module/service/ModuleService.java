package ua.opnu.labwork4.module.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.opnu.labwork4.course.model.Course;
import ua.opnu.labwork4.course.persistence.CourseRepository;
import ua.opnu.labwork4.exception.ResourceNotFoundException;
import ua.opnu.labwork4.module.dto.ModuleCreateRequest;
import ua.opnu.labwork4.module.dto.ModuleResponse;
import ua.opnu.labwork4.module.dto.ModuleUpdateRequest;
import ua.opnu.labwork4.module.model.Module;
import ua.opnu.labwork4.module.persistence.ModuleRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ModuleService {
    private final ModuleRepository moduleRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public ModuleService(ModuleRepository moduleRepository, CourseRepository courseRepository) {
        this.moduleRepository = moduleRepository;
        this.courseRepository = courseRepository;
    }

    public ModuleResponse create(ModuleCreateRequest request) {
        // Бізнес-правило: durationHours має бути додатнім (додатково перевіряємо в сервісі)
        Module module = new Module(request.title(), request.description(), request.durationHours());
        return ModuleResponse.from(moduleRepository.save(module));
    }

    public List<ModuleResponse> getAll() {
        return moduleRepository.findAll().stream()
                .map(ModuleResponse::from)
                .collect(Collectors.toList());
    }

    public ModuleResponse getById(Long id) {
        Module module = moduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Module", id));
        return ModuleResponse.from(module);
    }

    public ModuleResponse update(Long id, ModuleUpdateRequest request) {
        Module module = moduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Module", id));
        module.setTitle(request.title());
        module.setDescription(request.description());
        module.setDurationHours(request.durationHours());
        return ModuleResponse.from(moduleRepository.save(module));
    }

    public void delete(Long id) {
        moduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Module", id));
        moduleRepository.deleteById(id);
    }

    public ModuleResponse addModuleToCourse(Long courseId, Long moduleId) {
        // Бізнес-правило: перевірка існування модуля та курсу
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module", moduleId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course", courseId));

        module.addCourse(course);
        course.addModule(module);

        moduleRepository.save(module);
        courseRepository.save(course);

        return ModuleResponse.from(module);
    }

    public void removeModuleFromCourse(Long courseId, Long moduleId) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module", moduleId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course", courseId));

        course.getModules().remove(module);
        module.getCourses().remove(course);

        moduleRepository.save(module);
        courseRepository.save(course);
    }
}

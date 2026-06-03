package ua.opnu.labwork4.module.dto;

import ua.opnu.labwork4.module.model.Module;

public record ModuleResponse(
        Long id,
        String title,
        String description,
        Integer durationHours
) {
    public static ModuleResponse from(Module module) {
        return new ModuleResponse(
                module.getId(),
                module.getTitle(),
                module.getDescription(),
                module.getDurationHours()
        );
    }
}

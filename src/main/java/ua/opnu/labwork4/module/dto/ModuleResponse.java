package ua.opnu.labwork4.module.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import ua.opnu.labwork4.module.model.Module;

@Schema(description = "Інформація про навчальний модуль")
public record ModuleResponse(

        @Schema(description = "Унікальний ідентифікатор модуля", example = "1")
        Long id,

        @Schema(description = "Назва модуля", example = "Вступ до Spring MVC")
        String title,

        @Schema(description = "Опис модуля", example = "Основи архітектури MVC, обробка HTTP-запитів, анотації @Controller та @RequestMapping")
        String description,

        @Schema(description = "Тривалість модуля в годинах", example = "8")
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

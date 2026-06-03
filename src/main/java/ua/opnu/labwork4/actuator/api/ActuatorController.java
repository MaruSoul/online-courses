package ua.opnu.labwork4.actuator.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/actuator")
@Tag(name = "Метрики сервісу", description = "Моніторинг стану сервісу та збір метрик (поки що заглушка)")
public class ActuatorController {

    @GetMapping("/health")
    @Operation(
            summary = "Перевірка стану сервісу",
            description = "Повертає поточний стан сервісу (поки що заглушка)"
    )
    @ApiResponse(responseCode = "200", description = "Сервіс працює нормально")
    public ResponseEntity<String> getHealth() {
        return ResponseEntity.ok("GET /actuator/health OK");
    }

    @GetMapping("/metrics")
    @Operation(
            summary = "Список доступних метрик",
            description = "Повертає перелік усіх зареєстрованих метрик сервісу (поки що заглушка)"
    )
    @ApiResponse(responseCode = "200", description = "Список метрик успішно отримано")
    public ResponseEntity<String> getMetrics() {
        return ResponseEntity.ok("GET /actuator/metrics OK");
    }

    @GetMapping("/prometheus")
    @Operation(
            summary = "Метрики у форматі Prometheus",
            description = "Повертає метрики у текстовому форматі для систем моніторингу (поки що заглушка)"
    )
    @ApiResponse(responseCode = "200", description = "Метрики у форматі Prometheus успішно отримано")
    public ResponseEntity<String> getPrometheusMetrics() {
        return ResponseEntity.ok("GET /actuator/prometheus OK");
    }
}

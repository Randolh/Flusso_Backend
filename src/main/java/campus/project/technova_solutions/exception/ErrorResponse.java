package campus.project.technova_solutions.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Estructura estándar de las respuestas de error de la API")
public record ErrorResponse(
        @Schema(description = "Fecha y hora en que ocurrió el error", example = "2026-11-26T10:15:30")
        LocalDateTime timestamp,

        @Schema(description = "Código de estado HTTP", example = "400")
        int status,

        @Schema(description = "Nombre del estado HTTP", example = "Bad Request")
        String error,

        @Schema(description = "Mensaje descriptivo del error", example = "Error de validación en los datos enviados")
        String message,

        @Schema(description = "Ruta del endpoint que generó el error", example = "/api/tickets")
        String path,

        @Schema(description = "Detalle de los errores de validación por campo (opcional)",
                example = "[\"titulo: El título es obligatorio\"]", nullable = true)
        @JsonInclude(JsonInclude.Include.NON_EMPTY)
        List<String> details
) {}

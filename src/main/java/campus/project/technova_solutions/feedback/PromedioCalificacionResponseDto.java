package campus.project.technova_solutions.feedback;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Promedio de calificaciones recibidas por un técnico")
public record PromedioCalificacionResponseDto(
        @Schema(description = "ID del técnico", example = "2")
        Long tecnicoId,

        @Schema(description = "Nombre del técnico", example = "Carlos Gómez")
        String tecnicoNombre,

        @Schema(description = "Promedio de calificación (0.0 si no tiene tickets calificados)", example = "4.5")
        Double promedioCalificacion,

        @Schema(description = "Total de tickets calificados del técnico", example = "8")
        long totalTicketsCalificados
) {}

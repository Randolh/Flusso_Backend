package campus.project.technova_solutions.report;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Métricas de desempeño individual por técnico")
public record EstadisticaTecnicoResponseDto(
        @Schema(description = "ID del técnico", example = "2")
        Long tecnicoId,
        @Schema(description = "Nombre del técnico", example = "Carlos Méndez")
        String nombreTecnico,
        @Schema(description = "Total de tickets asignados", example = "8")
        long cantidadAsignados,
        @Schema(description = "Total de tickets resueltos o cerrados", example = "6")
        long cantidadResueltos,
        @Schema(description = "Tiempo promedio de resolución en horas del técnico", example = "5.25")
        double promedioHorasResolucion
) {}

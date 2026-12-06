package campus.project.technova_solutions.report;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Promedio de horas de resolución para un día de la semana")
public record ResolucionDiariaResponseDto(
        @Schema(description = "Día de la semana abreviado", example = "Lun")
        String dia,
        @Schema(description = "Tiempo promedio de resolución en horas", example = "4.5")
        double horas
) {}

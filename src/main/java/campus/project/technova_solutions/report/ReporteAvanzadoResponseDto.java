package campus.project.technova_solutions.report;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "Estadísticas avanzadas de resolución y carga por técnico")
public record ReporteAvanzadoResponseDto(
        @Schema(description = "Tiempo promedio de resolución en horas", example = "4.5")
        double promedioHorasResolucion,
        @Schema(description = "Desglose de tickets atendidos por cada técnico")
        List<EstadisticaTecnicoResponseDto> ticketsPorTecnico
) {}

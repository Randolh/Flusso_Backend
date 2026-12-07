package campus.project.technova_solutions.report;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.util.List;

@Schema(description = "Estadísticas avanzadas de resolución y carga por técnico")
public record ReporteAvanzadoResponseDto(
        @Schema(description = "Fecha inicial del rango aplicado (null si es histórico completo)", example = "2026-12-01", nullable = true)
        LocalDate fechaInicio,
        @Schema(description = "Fecha final del rango aplicado (null si es histórico completo)", example = "2026-12-05", nullable = true)
        LocalDate fechaFin,
        @Schema(description = "Tiempo promedio global de resolución en horas", example = "4.5")
        double promedioHorasResolucion,
        @Schema(description = "Desglose de tickets atendidos por cada técnico")
        List<EstadisticaTecnicoResponseDto> ticketsPorTecnico,
        @Schema(description = "Promedio de resolución por día de la semana actual (Lun-Dom)")
        List<ResolucionDiariaResponseDto> resolucionSemanal
) {}

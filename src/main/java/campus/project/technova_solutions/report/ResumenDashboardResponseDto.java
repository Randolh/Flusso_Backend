package campus.project.technova_solutions.report;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "Resumen de indicadores de tickets para el dashboard")
public record ResumenDashboardResponseDto(
        @Schema(description = "Fecha inicial del rango aplicado (null si es histórico completo)", example = "2026-12-01", nullable = true)
        LocalDate fechaInicio,
        @Schema(description = "Fecha final del rango aplicado (null si es histórico completo)", example = "2026-12-05", nullable = true)
        LocalDate fechaFin,
        @Schema(description = "Total de tickets visibles para el rol", example = "25")
        long totalTickets,
        @Schema(description = "Cantidad en estado ABIERTA", example = "5")
        long ticketsAbiertos,
        @Schema(description = "Cantidad en estado ASIGNADA", example = "4")
        long ticketsAsignados,
        @Schema(description = "Cantidad en estado EN_PROCESO", example = "6")
        long ticketsEnProceso,
        @Schema(description = "Cantidad en estado RESUELTA", example = "3")
        long ticketsResueltos,
        @Schema(description = "Cantidad en estado CERRADA", example = "7")
        long ticketsCerrados
) {}

package campus.project.technova_solutions.ticket;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Estado actual del Acuerdo de Nivel de Servicio (SLA) de un ticket")
public record SlaStatusResponseDto(
        @Schema(description = "Minutos restantes antes del vencimiento del SLA (0 si ya venció)", example = "125")
        long minutosRestantes,

        @Schema(description = "Indica si el SLA está vencido", example = "false")
        boolean estaVencido,

        @Schema(description = "Porcentaje del tiempo SLA consumido (0.0 a 100.0)", example = "47.92")
        double porcentajeConsumido
) {
}

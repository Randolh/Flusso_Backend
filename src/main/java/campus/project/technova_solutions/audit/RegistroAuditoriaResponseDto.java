package campus.project.technova_solutions.audit;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Registro de auditoría administrativa")
public record RegistroAuditoriaResponseDto(
        @Schema(description = "ID del registro de auditoría", example = "1")
        Long id,
        @Schema(description = "Acción ejecutada", example = "TICKET_ASIGNADO")
        String accion,
        @Schema(description = "Tipo de entidad afectada", example = "TICKET")
        String tipoEntidad,
        @Schema(description = "ID de la entidad afectada", example = "10")
        Long entidadId,
        @Schema(description = "Detalle descriptivo de la operación", example = "Asignado a técnico: Carlos Méndez")
        String detalles,
        @Schema(description = "Usuario responsable de la operación", example = "Administrador Flusso")
        String nombreResponsable,
        @Schema(description = "Fecha y hora de la operación")
        LocalDateTime fechaRegistro
) {
    public static RegistroAuditoriaResponseDto desde(BitacoraAuditoria registro) {
        return new RegistroAuditoriaResponseDto(
                registro.getId(),
                registro.getAccion(),
                registro.getTipoEntidad(),
                registro.getEntidadId(),
                registro.getDetalles(),
                registro.getUsuario().getNombre(),
                registro.getFechaRegistro()
        );
    }
}

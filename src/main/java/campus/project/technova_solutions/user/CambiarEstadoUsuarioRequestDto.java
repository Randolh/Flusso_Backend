package campus.project.technova_solutions.user;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Datos para activar o desactivar la cuenta de un usuario")
public record CambiarEstadoUsuarioRequestDto(
        @NotNull(message = "El estado activo es obligatorio")
        @Schema(description = "Nuevo estado de la cuenta (true = activa, false = desactivada)", example = "false", requiredMode = Schema.RequiredMode.REQUIRED)
        Boolean active
) {}

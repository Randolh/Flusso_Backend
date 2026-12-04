package campus.project.technova_solutions.user;

import campus.project.technova_solutions.enums.Rol;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Datos para actualizar el rol de un usuario")
public record CambiarRolRequestDto(
        @NotNull(message = "El nuevo rol es obligatorio")
        @Schema(description = "Nuevo rol a asignar", example = "TECHNICIAN", requiredMode = Schema.RequiredMode.REQUIRED)
        Rol rol
) {}

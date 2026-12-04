package campus.project.technova_solutions.user;

import campus.project.technova_solutions.enums.Rol;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos para que un administrador cree un nuevo usuario con rol específico")
public record CrearUsuarioAdminRequestDto(
        @NotBlank(message = "El nombre es obligatorio.")
        @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres.")
        @Schema(description = "Nombre completo del usuario", example = "Carlos Gómez", minLength = 3, maxLength = 100, requiredMode = Schema.RequiredMode.REQUIRED)
        String nombre,

        @NotBlank(message = "El correo electrónico es obligatorio.")
        @Email(message = "El correo electrónico no tiene un formato válido.")
        @Size(max = 150, message = "El correo electrónico no puede superar los 150 caracteres.")
        @Schema(description = "Correo electrónico único", example = "carlos@technova.com", format = "email", maxLength = 150, requiredMode = Schema.RequiredMode.REQUIRED)
        String email,

        @NotBlank(message = "La contraseña es obligatoria.")
        @Size(min = 8, max = 72, message = "La contraseña debe tener entre 8 y 72 caracteres.")
        @Schema(description = "Contraseña inicial de acceso", example = "Password123!", minLength = 8, maxLength = 72, requiredMode = Schema.RequiredMode.REQUIRED)
        String password,

        @NotNull(message = "El rol es obligatorio.")
        @Schema(description = "Rol asignado al usuario", example = "TECHNICIAN", requiredMode = Schema.RequiredMode.REQUIRED)
        Rol rol
) {}

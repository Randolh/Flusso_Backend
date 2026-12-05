
package campus.project.technova_solutions.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos para registrar un nuevo usuario con rol USER")
public class RegisterRequestDto {

    @NotBlank(message = "El nombre es obligatorio.")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres.")
    @Schema(description = "Nombre completo del usuario", example = "Claire Redfield", minLength = 3, maxLength = 100, requiredMode = Schema.RequiredMode.REQUIRED)
    private String nombre;

    @NotBlank(message = "El correo electrónico es obligatorio.")
    @Email(message = "El correo electrónico no tiene un formato válido.")
    @Size(max = 150)
    @Schema(description = "Correo electrónico único", example = "claire@technova.com", format = "email", maxLength = 150, requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;

    @NotBlank(message = "La contraseña es obligatoria.")
    @Size(min = 8, max = 72,
          message = "La contraseña debe tener entre 8 y 72 caracteres.")
    // Se usan clases Unicode (\p{Lu}, \p{Ll}) para que letras como Ñ o á también cuenten como mayúscula/minúscula.
    // El símbolo es cualquier carácter que no sea letra, número ni espacio.
    @Pattern(regexp = "^(?=.*\\p{Ll})(?=.*\\p{Lu})(?=.*\\d)(?=.*[^\\p{L}\\p{N}\\s]).*$",
             message = "La contraseña debe incluir al menos una mayúscula, una minúscula, un número y un símbolo.")
    @Schema(description = "Contraseña de acceso. Debe incluir al menos una mayúscula, una minúscula, un número y un símbolo.",
            example = "Password123!", minLength = 8, maxLength = 72,
            pattern = "^(?=.*\\p{Ll})(?=.*\\p{Lu})(?=.*\\d)(?=.*[^\\p{L}\\p{N}\\s]).*$",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String password;

    public RegisterRequestDto() {
    }

    public RegisterRequestDto(String nombre, String email, String password) {
        this.nombre = nombre;
        this.email = email;
        this.password = password;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}


package campus.project.technova_solutions.auth;

import campus.project.technova_solutions.enums.Rol;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Respuesta de autenticación con token JWT y datos del usuario")
public class AuthResponseDto {

    @Schema(description = "Token JWT para autenticar las siguientes peticiones", example = "eyJhbGciOiJIUzI1NiJ9...")
    private String token;

    @Schema(description = "Tipo de token", example = "Bearer")
    private String tokenType;

    @Schema(description = "ID del usuario autenticado", example = "3")
    private Long id;

    @Schema(description = "Nombre completo del usuario", example = "Claire Redfield")
    private String nombre;

    @Schema(description = "Correo electrónico del usuario", example = "claire@technova.com", format = "email")
    private String email;

    @Schema(description = "Rol del usuario en el sistema", example = "USER")
    private Rol rol;

    public AuthResponseDto() {
    }

    public AuthResponseDto(String token, String tokenType,
                           Long id, String nombre,
                           String email, Rol rol) {
        this.token = token;
        this.tokenType = tokenType;
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.rol = rol;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }
}

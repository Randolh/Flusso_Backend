
package campus.project.technova_solutions.user;

import campus.project.technova_solutions.enums.Rol;
import java.time.LocalDateTime;
import io.swagger.v3.oas.annotations.media.Schema;


@Schema(description = "Información pública de un usuario")
public class UserResponseDto {

    @Schema(description = "ID del usuario", example = "3", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Nombre completo del usuario", example = "Ana Pérez")
    private String nombre;

    @Schema(description = "Correo electrónico del usuario", example = "ana.perez@technova.com", format = "email")
    private String email;

    @Schema(description = "Correo electrónico del usuario", example = "ana.perez@technova.com", format = "email")
    private Rol rol;
    
    private boolean active;
    private LocalDateTime createdAt;

    public UserResponseDto() {
    }

    public UserResponseDto(
            Long id,
            String nombre,
            String email,
            Rol rol,
            boolean active,
            LocalDateTime createdAt) {

        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.rol = rol;
        this.active = active;
        this.createdAt = createdAt;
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

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

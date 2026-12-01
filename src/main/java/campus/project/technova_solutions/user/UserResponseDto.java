
package campus.project.technova_solutions.user;

import campus.project.technova_solutions.enums.Rol;
import java.time.LocalDateTime;

public class UserResponseDto {

    private Long id;
    private String nombre;
    private String email;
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


package campus.project.technova_solutions.comment;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos para crear un comentario en un ticket")
public class CommentRequestDto {

    @NotBlank(message = "El comentario no puede estar vacío")
    @Size(max = 500, message = "El comentario no puede superar los 500 caracteres")
    @Schema(description = "Texto del comentario", example = "Se reemplazó el cable de red", maxLength = 500, requiredMode = Schema.RequiredMode.REQUIRED)
    private String contenido;

    public CommentRequestDto() {
    }

    public CommentRequestDto(String contenido) {
        this.contenido = contenido;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }
}

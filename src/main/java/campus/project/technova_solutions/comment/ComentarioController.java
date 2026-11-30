
package campus.project.technova_solutions.comment;

import campus.project.technova_solutions.user.Usuario;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets/{ticketId}/comments")
public class ComentarioController {

    private final ComentarioService comentarioService;

    public ComentarioController(ComentarioService comentarioService) {
        this.comentarioService = comentarioService;
    }

    // Obtiene los comentarios asociados a un ticket.
    @GetMapping
    public List<CommentResponseDto> listarComentarios(
            @PathVariable Long ticketId,
            @RequestAttribute("usuarioActual") Usuario usuarioActual) {

        return comentarioService.listarComentarios(
                ticketId,
                usuarioActual
        );
    }

    // Registra un comentario nuevo en el ticket.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommentResponseDto crearComentario(
            @PathVariable Long ticketId,
            @Valid @RequestBody CommentRequestDto request,
            @RequestAttribute("usuarioActual") Usuario usuarioActual) {

        return comentarioService.crearComentario(
                ticketId,
                request.getContenido(),
                usuarioActual
        );
    }
}

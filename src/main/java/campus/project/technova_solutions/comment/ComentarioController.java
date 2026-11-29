
package campus.project.technova_solutions.comment;

import campus.project.technova_solutions.user.Usuario;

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
    public List<Comentario> listarComentarios(
            @PathVariable Long ticketId,
            @RequestAttribute("usuarioActual") Usuario usuarioActual) {

        return comentarioService.listarComentarios(
                ticketId,
                usuarioActual
        );
    }

    // Registra un nuevo comentario en el ticket.
    @PostMapping
public Comentario crearComentario(
        @PathVariable Long ticketId,
        @RequestBody CommentRequestDto request,
        @RequestAttribute("usuarioActual") Usuario usuarioActual) {

    return comentarioService.crearComentario(
            ticketId,
            request.getContenido(),
            usuarioActual
    );
}
}


package campus.project.technova_solutions.comment;

import campus.project.technova_solutions.user.Usuario;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets/{ticketId}/comments")
@Tag(name = "Comentarios", description = "Comentarios cronológicos asociados a un ticket")
public class ComentarioController {

    private final ComentarioService comentarioService;

    public ComentarioController(ComentarioService comentarioService) {
        this.comentarioService = comentarioService;
    }

    // Obtiene los comentarios asociados a un ticket.
    @Operation(summary = "Listar comentarios", description = "Devuelve los comentarios del ticket en orden cronológico.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Comentarios obtenidos correctamente"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Sin permisos para acceder al ticket"),
            @ApiResponse(responseCode = "404", description = "Ticket no encontrado")
    })
    @GetMapping
    public List<CommentResponseDto> listarComentarios(
            @Parameter(description = "ID del ticket") @PathVariable Long ticketId,
            @Parameter(hidden = true) @RequestAttribute("usuarioActual") Usuario usuarioActual) {

        return comentarioService.listarComentarios(
                ticketId,
                usuarioActual
        );
    }

    // Registra un comentario nuevo en el ticket.
    @Operation(summary = "Crear comentario", description = "Agrega un comentario al ticket.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Comentario creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Sin permisos para acceder al ticket"),
            @ApiResponse(responseCode = "404", description = "Ticket no encontrado"),
            @ApiResponse(responseCode = "409", description = "No se puede comentar en un ticket cerrado")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommentResponseDto crearComentario(
            @Parameter(description = "ID del ticket") @PathVariable Long ticketId,
            @Valid @RequestBody CommentRequestDto request,
            @Parameter(hidden = true) @RequestAttribute("usuarioActual") Usuario usuarioActual) {

        return comentarioService.crearComentario(
                ticketId,
                request.getContenido(),
                usuarioActual
        );
    }
}

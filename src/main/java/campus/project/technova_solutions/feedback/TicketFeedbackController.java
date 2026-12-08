package campus.project.technova_solutions.feedback;

import campus.project.technova_solutions.user.Usuario;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@Tag(name = "Calificaciones", description = "Calificación de la atención de tickets cerrados")
public class TicketFeedbackController {

    private final TicketFeedbackService feedbackService;

    public TicketFeedbackController(TicketFeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @Operation(summary = "Calificar un ticket cerrado",
            description = "Solo el USER creador del ticket puede calificarlo, una única vez y únicamente si está CERRADA.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Calificación registrada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o ticket no está CERRADA"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida"),
            @ApiResponse(responseCode = "403", description = "El usuario no es el creador del ticket"),
            @ApiResponse(responseCode = "404", description = "Ticket no encontrado"),
            @ApiResponse(responseCode = "409", description = "El ticket ya fue calificado")
    })
    @PostMapping("/tickets/{id}/feedback")
    public ResponseEntity<FeedbackResponseDto> calificarTicket(
            @PathVariable Long id,
            @Valid @RequestBody FeedbackRequestDto request,
            @RequestAttribute("usuarioActual") Usuario usuarioActual) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(feedbackService.calificarTicket(id, request, usuarioActual));
    }

    @Operation(summary = "Promedio de calificación de un técnico",
            description = "Devuelve el promedio de calificación y el total de tickets calificados del técnico (solo ADMIN).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Promedio obtenido correctamente"),
            @ApiResponse(responseCode = "400", description = "El usuario indicado no es técnico"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado (requiere rol ADMIN)"),
            @ApiResponse(responseCode = "404", description = "Técnico no encontrado")
    })
    @GetMapping("/technicians/{id}/promedio-calificacion")
    public ResponseEntity<PromedioCalificacionResponseDto> promedioCalificacion(@PathVariable Long id) {
        return ResponseEntity.ok(feedbackService.promedioPorTecnico(id));
    }
}

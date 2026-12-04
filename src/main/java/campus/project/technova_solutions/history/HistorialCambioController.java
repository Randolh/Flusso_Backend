package campus.project.technova_solutions.history;

import campus.project.technova_solutions.exception.UnauthorizedException;
import campus.project.technova_solutions.user.UsuarioRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tickets/{ticketId}/history")
@Tag(name = "Historial de Cambios", description = "Consulta cronológica de transiciones de estado de un ticket")
public class HistorialCambioController {

    private final HistorialCambioService historialCambioService;
    private final UsuarioRepository usuarioRepository;

    public HistorialCambioController(
            HistorialCambioService historialCambioService,
            UsuarioRepository usuarioRepository) {
        this.historialCambioService = historialCambioService;
        this.usuarioRepository = usuarioRepository;
    }

    // Consulta en orden cronológico el historial de cambios de estado de un ticket
    @Operation(summary = "Consultar historial", description = "Devuelve los cambios de estado del ticket en orden cronológico.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Historial obtenido correctamente"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Sin permisos para acceder al ticket"),
            @ApiResponse(responseCode = "404", description = "Ticket no encontrado")
    })
    @GetMapping
    public ResponseEntity<List<HistorialCambioResponseDto>> obtenerHistorial(
            @Parameter(description = "ID del ticket") @PathVariable Long ticketId,
            Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new UnauthorizedException("Autenticación requerida");
        }
        Long usuarioActualId = usuarioRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new UnauthorizedException("Usuario autenticado no encontrado"))
                .getId();
        return ResponseEntity.ok(historialCambioService.obtenerHistorialPorTicket(ticketId, usuarioActualId));
    }
}

package campus.project.technova_solutions.history;

import campus.project.technova_solutions.exception.UnauthorizedException;
import campus.project.technova_solutions.user.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tickets/{ticketId}/history")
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
    @GetMapping
    public ResponseEntity<List<HistorialCambioResponseDto>> obtenerHistorial(
            @PathVariable Long ticketId,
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

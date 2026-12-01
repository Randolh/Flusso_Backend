package campus.project.technova_solutions.ticket;

import campus.project.technova_solutions.exception.BadRequestException;
import campus.project.technova_solutions.exception.UnauthorizedException;
import campus.project.technova_solutions.common.PaginaResponseDto;
import campus.project.technova_solutions.enums.CategoriaTicket;
import campus.project.technova_solutions.enums.EstadoTicket;
import campus.project.technova_solutions.enums.PrioridadTicket;
import campus.project.technova_solutions.user.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private static final Set<String> CAMPOS_ORDEN_PERMITIDOS =
            Set.of("id", "fechaCreacion", "fechaActualizacion", "prioridad", "estado");

    private final TicketService ticketService;
    private final UsuarioRepository usuarioRepository;

    public TicketController(TicketService ticketService, UsuarioRepository usuarioRepository) {
        this.ticketService = ticketService;
        this.usuarioRepository = usuarioRepository;
    }

    // Lista tickets paginados aplicando búsqueda, filtros y visibilidad según el rol autenticado
    @GetMapping
    public ResponseEntity<PaginaResponseDto<TicketResponseDto>> listarTickets(
            Authentication authentication,
            @RequestParam(required = false) Long solicitanteId,
            @RequestParam(required = false) Long tecnicoId,
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) EstadoTicket estado,
            @RequestParam(required = false) PrioridadTicket prioridad,
            @RequestParam(required = false) CategoriaTicket categoria,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "fechaCreacion,desc") String sort) {
        Long usuarioActualId = obtenerUsuarioActualId(authentication);
        Pageable pageable = construirPageable(page, size, sort);
        return ResponseEntity.ok(ticketService.listarTickets(
                usuarioActualId, solicitanteId, tecnicoId, id, search, estado, prioridad, categoria, pageable));
    }

    // Consulta el detalle de un ticket validando permisos de lectura
    @GetMapping("/{id}")
    public ResponseEntity<TicketResponseDto> obtenerTicket(
            @PathVariable Long id,
            Authentication authentication) {
        Long usuarioActualId = obtenerUsuarioActualId(authentication);
        return ResponseEntity.ok(ticketService.obtenerPorId(id, usuarioActualId));
    }

    // Crea una nueva solicitud de soporte en estado inicial ABIERTA
    @PostMapping
    public ResponseEntity<TicketResponseDto> crearTicket(
            @Valid @RequestBody CrearTicketRequestDto request,
            Authentication authentication) {
        Long usuarioActualId = obtenerUsuarioActualId(authentication);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ticketService.crearTicket(request, usuarioActualId));
    }

    // Permite al solicitante editar el ticket mientras siga ABIERTA y sin asignar
    @PutMapping("/{id}")
    public ResponseEntity<TicketResponseDto> actualizarTicket(
            @PathVariable Long id,
            @Valid @RequestBody ActualizarTicketRequestDto request,
            Authentication authentication) {
        Long usuarioActualId = obtenerUsuarioActualId(authentication);
        return ResponseEntity.ok(ticketService.actualizarTicket(id, request, usuarioActualId));
    }

    // Asigna o reasigna un técnico al ticket (solo ADMIN)
    @PatchMapping("/{id}/assign")
    public ResponseEntity<TicketResponseDto> asignarTecnico(
            @PathVariable Long id,
            @Valid @RequestBody AsignarTecnicoRequestDto request,
            Authentication authentication) {
        Long adminId = obtenerUsuarioActualId(authentication);
        return ResponseEntity.ok(ticketService.asignarTecnico(id, request, adminId));
    }

    // Cambia el estado del ticket respetando las transiciones y roles permitidos
    @PatchMapping("/{id}/status")
    public ResponseEntity<TicketResponseDto> cambiarEstado(
            @PathVariable Long id,
            @Valid @RequestBody CambiarEstadoRequestDto request,
            Authentication authentication) {
        Long usuarioActualId = obtenerUsuarioActualId(authentication);
        return ResponseEntity.ok(ticketService.cambiarEstado(id, request, usuarioActualId));
    }

    private Long obtenerUsuarioActualId(Authentication authentication) {
        // Resuelve el ID desde el correo del usuario autenticado en Spring Security
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new UnauthorizedException("Autenticación requerida");
        }
        return usuarioRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new UnauthorizedException("Usuario autenticado no encontrado"))
                .getId();
    }

    private Pageable construirPageable(int page, int size, String sort) {
        if (page < 0 || size < 1 || size > 100) {
            throw new BadRequestException("Parámetros de paginación inválidos");
        }
        String[] partes = (sort == null || sort.isBlank()) ? new String[]{"fechaCreacion", "desc"} : sort.split(",");
        String campo = partes[0].trim();
        if (!CAMPOS_ORDEN_PERMITIDOS.contains(campo)) {
            throw new BadRequestException("Campo de ordenamiento inválido");
        }
        Sort.Direction direccion = (partes.length > 1 && "asc".equalsIgnoreCase(partes[1].trim()))
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;
        return PageRequest.of(page, size, Sort.by(direccion, campo));
    }
}

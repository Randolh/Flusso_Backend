package campus.project.technova_solutions.ticket;

import campus.project.technova_solutions.exception.BadRequestException;
import campus.project.technova_solutions.exception.UnauthorizedException;
import campus.project.technova_solutions.common.PaginaResponseDto;
import campus.project.technova_solutions.enums.CategoriaTicket;
import campus.project.technova_solutions.enums.EstadoTicket;
import campus.project.technova_solutions.enums.PrioridadTicket;
import campus.project.technova_solutions.user.UsuarioRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Set;
import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@Tag(name = "Tickets", description = "Gestión de incidencias, filtros, paginación y ciclo de vida")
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
    @Operation(summary = "Listar tickets", description = "Lista tickets paginados con búsqueda y filtros, según la visibilidad del rol autenticado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tickets obtenidos correctamente"),
            @ApiResponse(responseCode = "400", description = "Filtros, paginación u ordenamiento inválidos"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido")
    })
    @GetMapping
    public ResponseEntity<PaginaResponseDto<TicketResponseDto>> listarTickets(
            Authentication authentication,
            @Parameter(description = "Filtrar por ID del solicitante (solo aplica para ADMIN)") @RequestParam(required = false) Long solicitanteId,
            @Parameter(description = "Filtrar por ID del técnico asignado (solo aplica para ADMIN)") @RequestParam(required = false) Long tecnicoId,
            @Parameter(description = "Filtrar por ID del ticket") @RequestParam(required = false) Long id,
            @Parameter(description = "Texto a buscar") @RequestParam(required = false) String search,
            @Parameter(description = "Filtrar por estado") @RequestParam(required = false) EstadoTicket status,
            @Parameter(description = "Filtrar por prioridad") @RequestParam(required = false) PrioridadTicket priority,
            @Parameter(description = "Filtrar por categoría") @RequestParam(required = false) CategoriaTicket category,
            @Parameter(description = "Número de página (base 0)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Tamaño de página (1-100)") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Orden: campo,dirección. Campos: id, fechaCreacion, fechaActualizacion, prioridad, estado") @RequestParam(defaultValue = "fechaCreacion,desc") String sort) {
        Long usuarioActualId = obtenerUsuarioActualId(authentication);
        Pageable pageable = construirPageable(page, size, sort);
        return ResponseEntity.ok(ticketService.listarTickets(
                usuarioActualId, solicitanteId, tecnicoId, id, search, status, priority, category, pageable));
    }

    // Consulta el detalle de un ticket validando permisos de lectura
    @Operation(summary = "Consultar ticket", description = "Devuelve el detalle de un ticket si el usuario tiene acceso.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Ticket obtenido correctamente"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Sin permisos para acceder al ticket"),
            @ApiResponse(responseCode = "404", description = "Ticket no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<TicketResponseDto> obtenerTicket(
            @Parameter(description = "ID del ticket") @PathVariable Long id,
            Authentication authentication) {
        Long usuarioActualId = obtenerUsuarioActualId(authentication);
        return ResponseEntity.ok(ticketService.obtenerPorId(id, usuarioActualId));
    }

    // Crea una nueva solicitud de soporte en estado inicial ABIERTA
    @Operation(summary = "Crear ticket", description = "Crea una solicitud de soporte en estado ABIERTA.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Ticket creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido")
    })
    @PostMapping
    public ResponseEntity<TicketResponseDto> crearTicket(
            @Valid @RequestBody CrearTicketRequestDto request,
            Authentication authentication) {
        Long usuarioActualId = obtenerUsuarioActualId(authentication);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ticketService.crearTicket(request, usuarioActualId));
    }

    // Permite al solicitante editar el ticket mientras siga ABIERTA y sin asignar
    @Operation(summary = "Actualizar ticket", description = "Permite al solicitante editar el ticket mientras siga ABIERTA y sin técnico asignado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Ticket actualizado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Solo el solicitante puede modificar el ticket"),
            @ApiResponse(responseCode = "404", description = "Ticket no encontrado"),
            @ApiResponse(responseCode = "409", description = "El ticket ya no se puede modificar")
    })
    @PutMapping("/{id}")
    public ResponseEntity<TicketResponseDto> actualizarTicket(
            @Parameter(description = "ID del ticket") @PathVariable Long id,
            @Valid @RequestBody ActualizarTicketRequestDto request,
            Authentication authentication) {
        Long usuarioActualId = obtenerUsuarioActualId(authentication);
        return ResponseEntity.ok(ticketService.actualizarTicket(id, request, usuarioActualId));
    }

    // Asigna o reasigna un técnico al ticket (solo ADMIN)
    @Operation(summary = "Asignar técnico", description = "Asigna o reasigna un técnico al ticket (solo ADMIN).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Técnico asignado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado (requiere rol ADMIN)"),
            @ApiResponse(responseCode = "404", description = "Ticket o técnico no encontrado"),
            @ApiResponse(responseCode = "409", description = "Estado del ticket no permitido o técnico no activo")
    })
    @PatchMapping("/{id}/assign")
    public ResponseEntity<TicketResponseDto> asignarTecnico(
            @Parameter(description = "ID del ticket") @PathVariable Long id,
            @Valid @RequestBody AsignarTecnicoRequestDto request,
            Authentication authentication) {
        Long adminId = obtenerUsuarioActualId(authentication);
        return ResponseEntity.ok(ticketService.asignarTecnico(id, request, adminId));
    }

    
@Operation(
        summary = "Autoasignar tickets críticos y de hardware",
        description = "Distribuye los tickets ABIERTA con prioridad CRITICA o categoría HARDWARE entre los técnicos activos con menor carga laboral (solo ADMIN)."
)
@ApiResponses({
        @ApiResponse(responseCode = "200", description = "Tickets prioritarios autoasignados correctamente"),
        @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
        @ApiResponse(responseCode = "403", description = "Acceso denegado (requiere rol ADMIN)"),
        @ApiResponse(responseCode = "409", description = "No hay técnicos activos disponibles")
})
@PostMapping("/auto-asignar-criticos-hardware")
public ResponseEntity<List<TicketResponseDto>> autoAsignarTicketsCriticosHardware(
        Authentication authentication) {
    Long adminId = obtenerUsuarioActualId(authentication);

    return ResponseEntity.ok(
            ticketService.autoAsignarTicketsCriticosHardware(adminId)
    );
}
        
    
    ////Autoasignemostickets
    
@Operation(
        summary = "Autoasignar ticket",
        description = "Asigna automáticamente el ticket al técnico activo con menor carga de trabajo (solo ADMIN)."
)
@ApiResponses({
        @ApiResponse(responseCode = "200", description = "Ticket autoasignado correctamente"),
        @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
        @ApiResponse(responseCode = "403", description = "Acceso denegado (requiere rol ADMIN)"),
        @ApiResponse(responseCode = "404", description = "Ticket no encontrado"),
        @ApiResponse(responseCode = "409", description = "Ticket no disponible o no hay técnicos activos")
})
    @PostMapping("/{id}/auto-asignar")
    public ResponseEntity<TicketResponseDto> autoAsignarTicket(
            @Parameter(description = "ID del ticket") @PathVariable Long id,
            Authentication authentication) {
        Long adminId = obtenerUsuarioActualId(authentication);
        return ResponseEntity.ok(ticketService.autoAsignarTicket(id, adminId));
    }

    
    
  //AUTOASIGNAR POR LOTES
  
@Operation(
        summary = "Autoasignar tickets pendientes",
        description = "Distribuye todos los tickets ABIERTA entre los técnicos activos con menor carga de trabajo (solo ADMIN)."
)
@ApiResponses({
        @ApiResponse(responseCode = "200", description = "Tickets autoasignados correctamente"),
        @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
        @ApiResponse(responseCode = "403", description = "Acceso denegado (requiere rol ADMIN)"),
        @ApiResponse(responseCode = "409", description = "No hay técnicos activos disponibles")
})
@PostMapping("/auto-asignar-pendientes")
public ResponseEntity<List<TicketResponseDto>> autoAsignarTicketsPendientes(
        Authentication authentication) {
    Long adminId = obtenerUsuarioActualId(authentication);
    return ResponseEntity.ok(
            ticketService.autoAsignarTicketsPendientes(adminId)
    );
}
  
    
    
    
    
    // Cambia el estado del ticket respetando las transiciones y roles permitidos
    @Operation(summary = "Cambiar estado", description = "Cambia el estado del ticket respetando las transiciones y roles permitidos.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Estado actualizado correctamente"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
        @ApiResponse(responseCode = "403", description = "Sin permisos para realizar esta transición"),
        @ApiResponse(responseCode = "404", description = "Ticket no encontrado"),
        @ApiResponse(responseCode = "409", description = "Transición de estado no permitida")
    })
    @PatchMapping("/{id}/status")
    public ResponseEntity<TicketResponseDto> cambiarEstado(
            @Parameter(description = "ID del ticket") @PathVariable Long id,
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

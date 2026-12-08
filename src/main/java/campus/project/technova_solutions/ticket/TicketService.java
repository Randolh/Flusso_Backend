package campus.project.technova_solutions.ticket;

import campus.project.technova_solutions.audit.AuditoriaService;
import campus.project.technova_solutions.exception.ConflictException;
import campus.project.technova_solutions.exception.ForbiddenException;
import campus.project.technova_solutions.exception.ResourceNotFoundException;
import campus.project.technova_solutions.common.PaginaResponseDto;
import campus.project.technova_solutions.enums.CategoriaTicket;
import campus.project.technova_solutions.enums.EstadoTicket;
import campus.project.technova_solutions.enums.PrioridadTicket;
import campus.project.technova_solutions.enums.Rol;
import campus.project.technova_solutions.history.HistorialCambio;
import campus.project.technova_solutions.history.HistorialCambioRepository;
import campus.project.technova_solutions.user.Usuario;
import campus.project.technova_solutions.user.UsuarioRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UsuarioRepository usuarioRepository;
    private final HistorialCambioRepository historialCambioRepository;
    private final AuditoriaService auditoriaService;

    public TicketService(TicketRepository ticketRepository,
                         UsuarioRepository usuarioRepository,
                         HistorialCambioRepository historialCambioRepository,
                         AuditoriaService auditoriaService) {
        this.ticketRepository = ticketRepository;
        this.usuarioRepository = usuarioRepository;
        this.historialCambioRepository = historialCambioRepository;
        this.auditoriaService = auditoriaService;
    }

    @Transactional
    public TicketResponseDto crearTicket(CrearTicketRequestDto request, Long usuarioSolicitanteId) {
        Usuario solicitante = buscarUsuarioPorId(usuarioSolicitanteId);
        LocalDateTime ahora = LocalDateTime.now();

        Ticket ticket = new Ticket(
                request.titulo(),
                request.descripcion(),
                request.categoria(),
                request.prioridad(),
                EstadoTicket.ABIERTA,
                solicitante,
                null,
                ahora
        );
        ticket.setFechaActualizacion(ahora);
        ticket.setFechaLimiteResolucion(Ticket.calcularFechaLimite(ahora, request.prioridad()));

        Ticket guardado = ticketRepository.save(ticket);
        return TicketResponseDto.desde(guardado);
    }

    @Transactional(readOnly = true)
    public PaginaResponseDto<TicketResponseDto> listarTickets(Long usuarioActualId,
                                                              Long usuarioSolicitanteId,
                                                              Long tecnicoAsignadoId,
                                                              Long ticketId,
                                                              String search,
                                                              EstadoTicket estado,
                                                              PrioridadTicket prioridad,
                                                              CategoriaTicket categoria,
                                                              Pageable pageable) {
        Usuario usuarioActual = buscarUsuarioPorId(usuarioActualId);

        Long filtroSolicitante = usuarioSolicitanteId;
        Long filtroTecnico = tecnicoAsignadoId;

        if (usuarioActual.getRol() == Rol.USER) {
            filtroSolicitante = usuarioActual.getId();
            filtroTecnico = null;
        } else if (usuarioActual.getRol() == Rol.TECHNICIAN) {
            filtroTecnico = usuarioActual.getId();
            filtroSolicitante = null;
        }

        String busquedaNormalizada = (search == null || search.isBlank()) ? null : search.trim();

        return PaginaResponseDto.desde(ticketRepository.buscarFiltrados(
                filtroSolicitante,
                filtroTecnico,
                ticketId,
                busquedaNormalizada,
                estado,
                prioridad,
                categoria,
                pageable
        ).map(TicketResponseDto::desde));
    }

    @Transactional(readOnly = true)
    public TicketResponseDto obtenerPorId(Long ticketId, Long usuarioActualId) {
        Usuario usuarioActual = buscarUsuarioPorId(usuarioActualId);
        Ticket ticket = buscarTicketPorId(ticketId);
        validarAccesoLectura(ticket, usuarioActual);
        return TicketResponseDto.desde(ticket);
    }

    @Transactional
    public TicketResponseDto actualizarTicket(Long ticketId,
                                              ActualizarTicketRequestDto request,
                                              Long usuarioActualId) {
        Usuario usuarioActual = buscarUsuarioPorId(usuarioActualId);
        Ticket ticket = buscarTicketPorId(ticketId);

        if (!ticket.getUsuarioSolicitante().getId().equals(usuarioActual.getId())) {
            throw new ForbiddenException("Solo el usuario solicitante puede modificar este ticket");
        }
        if (ticket.getEstado() != EstadoTicket.ABIERTA || ticket.getTecnicoAsignado() != null) {
            throw new ConflictException("El ticket solo puede modificarse en estado ABIERTA y sin técnico asignado");
        }

        ticket.setTitulo(request.titulo());
        ticket.setDescripcion(request.descripcion());
        ticket.setCategoria(request.categoria());
        ticket.setPrioridad(request.prioridad());
        ticket.setFechaLimiteResolucion(Ticket.calcularFechaLimite(ticket.getFechaCreacion(), request.prioridad()));
        ticket.setFechaActualizacion(LocalDateTime.now());

        Ticket actualizado = ticketRepository.save(ticket);
        return TicketResponseDto.desde(actualizado);
    }

    @Transactional
    public TicketResponseDto asignarTecnico(Long ticketId,
                                          AsignarTecnicoRequestDto request,
                                          Long adminId) {
        Usuario admin = buscarUsuarioPorId(adminId);
        if (admin.getRol() != Rol.ADMIN) {
            throw new ForbiddenException("Solo un administrador puede asignar técnicos a los tickets");
        }

        Ticket ticket = buscarTicketPorId(ticketId);
        if (ticket.getEstado() != EstadoTicket.ABIERTA && ticket.getEstado() != EstadoTicket.ASIGNADA) {
            throw new ConflictException("Solo se pueden asignar o reasignar tickets en estado ABIERTA o ASIGNADA");
        }

        Usuario tecnico = buscarUsuarioPorId(request.tecnicoId());
        if (tecnico.getRol() != Rol.TECHNICIAN || !tecnico.isActivo()) {
            throw new ConflictException("El usuario seleccionado no es un técnico activo");
        }

        LocalDateTime ahora = LocalDateTime.now();
        EstadoTicket estadoAnterior = ticket.getEstado();
        Usuario tecnicoAnterior = ticket.getTecnicoAsignado();

        ticket.setTecnicoAsignado(tecnico);
        ticket.setEstado(EstadoTicket.ASIGNADA);
        ticket.setFechaActualizacion(ahora);

        Ticket actualizado = ticketRepository.save(ticket);

        if (estadoAnterior == EstadoTicket.ABIERTA) {
            HistorialCambio historial = new HistorialCambio(
                    estadoAnterior,
                    EstadoTicket.ASIGNADA,
                    actualizado,
                    admin,
                    ahora
            );
            historialCambioRepository.save(historial);
            auditoriaService.registrar("TICKET_ASIGNADO", "TICKET", actualizado.getId(),
                    "Asignado a técnico: " + tecnico.getNombre(), admin);
        } else {
            String nombrePrevio = tecnicoAnterior != null ? tecnicoAnterior.getNombre() : "N/A";
            auditoriaService.registrar("TICKET_REASIGNADO", "TICKET", actualizado.getId(),
                    "Reasignado de " + nombrePrevio + " a " + tecnico.getNombre(), admin);
        }

        return TicketResponseDto.desde(actualizado);
    }

    @Transactional
    public TicketResponseDto cambiarEstado(Long ticketId,
                                           CambiarEstadoRequestDto request,
                                           Long usuarioActualId) {
        Usuario usuarioActual = buscarUsuarioPorId(usuarioActualId);
        Ticket ticket = buscarTicketPorId(ticketId);

        EstadoTicket estadoActual = ticket.getEstado();
        EstadoTicket nuevoEstado = request.estado();

        if (estadoActual == EstadoTicket.CERRADA) {
            throw new ConflictException("No se puede cambiar el estado de un ticket que ya está CERRADA");
        }

        validarTransicionEstado(ticket, usuarioActual, estadoActual, nuevoEstado);

        LocalDateTime ahora = LocalDateTime.now();
        ticket.setEstado(nuevoEstado);
        ticket.setFechaActualizacion(ahora);
        // Registra la fecha de resolución para métricas y auditoría futura
        if (nuevoEstado == EstadoTicket.RESUELTA) {
            ticket.setFechaResolucion(ahora);
        }

        Ticket actualizado = ticketRepository.save(ticket);

        HistorialCambio historial = new HistorialCambio(
                estadoActual,
                nuevoEstado,
                actualizado,
                usuarioActual,
                ahora
        );
        historialCambioRepository.save(historial);

        return TicketResponseDto.desde(actualizado);
    }

    @Transactional(readOnly = true)
    public List<TicketResponseDto> listarTicketsVencidos(Long usuarioActualId) {
        Usuario usuarioActual = buscarUsuarioPorId(usuarioActualId);
        if (usuarioActual.getRol() != Rol.ADMIN) {
            throw new ForbiddenException("Solo un administrador puede consultar los tickets vencidos");
        }

        List<EstadoTicket> estadosActivos = List.of(
                EstadoTicket.ABIERTA,
                EstadoTicket.ASIGNADA,
                EstadoTicket.EN_PROCESO
        );

        return ticketRepository.findTicketsVencidos(estadosActivos, LocalDateTime.now())
                .stream()
                .map(TicketResponseDto::desde)
                .toList();
    }

    @Transactional(readOnly = true)
    public SlaStatusResponseDto obtenerEstadoSla(Long ticketId, Long usuarioActualId) {
        Usuario usuarioActual = buscarUsuarioPorId(usuarioActualId);
        Ticket ticket = buscarTicketPorId(ticketId);
        validarAccesoLectura(ticket, usuarioActual);

        LocalDateTime fechaCreacion = ticket.getFechaCreacion();
        LocalDateTime fechaLimite = ticket.getFechaLimiteResolucion() != null
                ? ticket.getFechaLimiteResolucion()
                : Ticket.calcularFechaLimite(fechaCreacion, ticket.getPrioridad());

        if (fechaCreacion == null || fechaLimite == null) {
            return new SlaStatusResponseDto(0L, false, 0.0);
        }

        LocalDateTime referencia = obtenerInstanteReferenciaSla(ticket);
        boolean estaVencido = referencia.isAfter(fechaLimite);
        long minutosRestantes = Math.max(0L, Duration.between(referencia, fechaLimite).toMinutes());

        long segundosTotales = Duration.between(fechaCreacion, fechaLimite).getSeconds();
        double porcentajeConsumido = 0.0;
        if (segundosTotales > 0) {
            long segundosTranscurridos = Duration.between(fechaCreacion, referencia).getSeconds();
            double porcentajeCrudo = (segundosTranscurridos * 100.0) / segundosTotales;
            double porcentajeAcotado = Math.min(100.0, Math.max(0.0, porcentajeCrudo));
            porcentajeConsumido = Math.round(porcentajeAcotado * 100.0) / 100.0;
        }

        return new SlaStatusResponseDto(minutosRestantes, estaVencido, porcentajeConsumido);
    }

    private LocalDateTime obtenerInstanteReferenciaSla(Ticket ticket) {
        if (ticket.getEstado() == EstadoTicket.RESUELTA || ticket.getEstado() == EstadoTicket.CERRADA) {
            if (ticket.getFechaResolucion() != null) {
                return ticket.getFechaResolucion();
            }
            if (ticket.getFechaActualizacion() != null) {
                return ticket.getFechaActualizacion();
            }
        }
        return LocalDateTime.now();
    }

    private void validarAccesoLectura(Ticket ticket, Usuario usuarioActual) {
        if (usuarioActual.getRol() == Rol.ADMIN) {
            return;
        }
        if (usuarioActual.getRol() == Rol.TECHNICIAN) {
            if (ticket.getTecnicoAsignado() == null
                    || !ticket.getTecnicoAsignado().getId().equals(usuarioActual.getId())) {
                throw new ForbiddenException("No tiene permisos para acceder a este ticket");
            }
            return;
        }
        if (!ticket.getUsuarioSolicitante().getId().equals(usuarioActual.getId())) {
            throw new ForbiddenException("No tiene permisos para acceder a este ticket");
        }
    }

    private void validarTransicionEstado(Ticket ticket,
                                         Usuario usuarioActual,
                                         EstadoTicket estadoActual,
                                         EstadoTicket nuevoEstado) {
        if (estadoActual == EstadoTicket.ASIGNADA && nuevoEstado == EstadoTicket.EN_PROCESO) {
            validarTecnicoAsignado(ticket, usuarioActual);
            return;
        }
        if (estadoActual == EstadoTicket.EN_PROCESO && nuevoEstado == EstadoTicket.RESUELTA) {
            validarTecnicoAsignado(ticket, usuarioActual);
            return;
        }
        if (estadoActual == EstadoTicket.RESUELTA && nuevoEstado == EstadoTicket.CERRADA) {
            if (usuarioActual.getRol() != Rol.USER
                    || !ticket.getUsuarioSolicitante().getId().equals(usuarioActual.getId())) {
                throw new ForbiddenException("Solo el usuario solicitante puede cerrar un ticket resuelto");
            }
            return;
        }

        throw new ConflictException("Transición de estado no permitida: " + estadoActual + " -> " + nuevoEstado);
    }

    private void validarTecnicoAsignado(Ticket ticket, Usuario usuarioActual) {
        if (usuarioActual.getRol() != Rol.TECHNICIAN
                || ticket.getTecnicoAsignado() == null
                || !ticket.getTecnicoAsignado().getId().equals(usuarioActual.getId())) {
            throw new ForbiddenException("Solo el técnico asignado puede realizar esta transición de estado");
        }
    }

    private Ticket buscarTicketPorId(Long ticketId) {
        return ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket no encontrado con id: " + ticketId));
    }

    private Usuario buscarUsuarioPorId(Long usuarioId) {
        return usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id: " + usuarioId));
    }
}

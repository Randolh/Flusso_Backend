package campus.project.technova_solutions.report;

import campus.project.technova_solutions.enums.EstadoTicket;
import campus.project.technova_solutions.enums.Rol;
import campus.project.technova_solutions.exception.BadRequestException;
import campus.project.technova_solutions.ticket.Ticket;
import campus.project.technova_solutions.ticket.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReportService {

    private final TicketRepository ticketRepository;

    public ReportService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Transactional(readOnly = true)
    public ResumenDashboardResponseDto obtenerResumen(Long usuarioId, Rol rol) {
        if (rol == Rol.USER) {
            return new ResumenDashboardResponseDto(
                    ticketRepository.countByUsuarioSolicitanteId(usuarioId),
                    ticketRepository.countByUsuarioSolicitanteIdAndEstado(usuarioId, EstadoTicket.ABIERTA),
                    ticketRepository.countByUsuarioSolicitanteIdAndEstado(usuarioId, EstadoTicket.ASIGNADA),
                    ticketRepository.countByUsuarioSolicitanteIdAndEstado(usuarioId, EstadoTicket.EN_PROCESO),
                    ticketRepository.countByUsuarioSolicitanteIdAndEstado(usuarioId, EstadoTicket.RESUELTA),
                    ticketRepository.countByUsuarioSolicitanteIdAndEstado(usuarioId, EstadoTicket.CERRADA)
            );
        }
        if (rol == Rol.TECHNICIAN) {
            return new ResumenDashboardResponseDto(
                    ticketRepository.countByTecnicoAsignadoId(usuarioId),
                    0L,
                    ticketRepository.countByTecnicoAsignadoIdAndEstado(usuarioId, EstadoTicket.ASIGNADA),
                    ticketRepository.countByTecnicoAsignadoIdAndEstado(usuarioId, EstadoTicket.EN_PROCESO),
                    ticketRepository.countByTecnicoAsignadoIdAndEstado(usuarioId, EstadoTicket.RESUELTA),
                    ticketRepository.countByTecnicoAsignadoIdAndEstado(usuarioId, EstadoTicket.CERRADA)
            );
        }
        return new ResumenDashboardResponseDto(
                ticketRepository.count(),
                ticketRepository.countByEstado(EstadoTicket.ABIERTA),
                ticketRepository.countByEstado(EstadoTicket.ASIGNADA),
                ticketRepository.countByEstado(EstadoTicket.EN_PROCESO),
                ticketRepository.countByEstado(EstadoTicket.RESUELTA),
                ticketRepository.countByEstado(EstadoTicket.CERRADA)
        );
    }

    @Transactional(readOnly = true)
    public ReporteAvanzadoResponseDto obtenerReporteAvanzado(LocalDate from, LocalDate to, boolean all) {
        LocalDate fechaInicio = null;
        LocalDate fechaFin = null;
        List<Ticket> ticketsResueltos;
        List<Ticket> ticketsAsignados;

        if (all) {
            ticketsResueltos = ticketRepository.findByFechaResolucionIsNotNull();
            ticketsAsignados = ticketRepository.findByTecnicoAsignadoIsNotNull();
        } else {
            LocalDate hoy = LocalDate.now();
            fechaInicio = (from != null) ? from : (to != null ? to.withDayOfMonth(1) : hoy.withDayOfMonth(1));
            fechaFin = (to != null) ? to : hoy;

            if (fechaInicio.isAfter(fechaFin)) {
                throw new BadRequestException("La fecha inicial no puede ser posterior a la fecha final");
            }

            LocalDateTime inicioDt = fechaInicio.atStartOfDay();
            LocalDateTime finExclusivo = fechaFin.plusDays(1).atStartOfDay();

            ticketsResueltos = ticketRepository
                    .findByFechaResolucionIsNotNullAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(
                            inicioDt, finExclusivo);
            ticketsAsignados = ticketRepository
                    .findByTecnicoAsignadoIsNotNullAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(
                            inicioDt, finExclusivo);
        }

        double promedioGlobal = calcularPromedioHoras(ticketsResueltos);

        Map<Long, List<Ticket>> agrupadosPorTecnico = ticketsAsignados.stream()
                .collect(Collectors.groupingBy(t -> t.getTecnicoAsignado().getId()));

        List<EstadisticaTecnicoResponseDto> porTecnico = agrupadosPorTecnico.entrySet().stream()
                .map(entry -> construirEstadisticaTecnico(entry.getKey(), entry.getValue()))
                .sorted(Comparator.comparingLong(EstadisticaTecnicoResponseDto::cantidadAsignados).reversed()
                        .thenComparing(EstadisticaTecnicoResponseDto::nombreTecnico, String.CASE_INSENSITIVE_ORDER))
                .toList();

        return new ReporteAvanzadoResponseDto(fechaInicio, fechaFin, promedioGlobal, porTecnico);
    }

    private EstadisticaTecnicoResponseDto construirEstadisticaTecnico(Long tecnicoId, List<Ticket> ticketsTecnico) {
        String nombreTecnico = ticketsTecnico.get(0).getTecnicoAsignado().getNombre();
        long cantidadAsignados = ticketsTecnico.size();

        List<Ticket> resueltos = ticketsTecnico.stream()
                .filter(t -> t.getEstado() == EstadoTicket.RESUELTA || t.getEstado() == EstadoTicket.CERRADA)
                .toList();

        return new EstadisticaTecnicoResponseDto(
                tecnicoId,
                nombreTecnico,
                cantidadAsignados,
                resueltos.size(),
                calcularPromedioHoras(resueltos)
        );
    }

    private double calcularPromedioHoras(List<Ticket> tickets) {
        List<Double> duraciones = tickets.stream()
                .filter(t -> t.getFechaCreacion() != null
                        && t.getFechaResolucion() != null
                        && !t.getFechaResolucion().isBefore(t.getFechaCreacion()))
                .map(t -> Duration.between(t.getFechaCreacion(), t.getFechaResolucion()).toMinutes() / 60.0)
                .toList();

        if (duraciones.isEmpty()) {
            return 0.0;
        }

        double totalHoras = duraciones.stream().mapToDouble(Double::doubleValue).sum();
        return Math.round((totalHoras / duraciones.size()) * 100.0) / 100.0;
    }
}

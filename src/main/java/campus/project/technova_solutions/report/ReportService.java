package campus.project.technova_solutions.report;

import campus.project.technova_solutions.enums.EstadoTicket;
import campus.project.technova_solutions.enums.Rol;
import campus.project.technova_solutions.ticket.Ticket;
import campus.project.technova_solutions.ticket.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.List;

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
    public ReporteAvanzadoResponseDto obtenerReporteAvanzado() {
        List<Ticket> ticketsResueltos = ticketRepository.findByFechaResolucionIsNotNull();
        // Evita división por cero cuando aún no existen tickets resueltos
        double promedioHoras = 0.0;
        if (!ticketsResueltos.isEmpty()) {
            double totalHoras = ticketsResueltos.stream()
                    .mapToDouble(t -> Duration.between(t.getFechaCreacion(), t.getFechaResolucion()).toMinutes() / 60.0)
                    .sum();
            promedioHoras = Math.round((totalHoras / ticketsResueltos.size()) * 100.0) / 100.0;
        }

        List<EstadisticaTecnicoResponseDto> porTecnico = ticketRepository.contarTicketsPorTecnico().stream()
                .map(fila -> new EstadisticaTecnicoResponseDto(
                        (Long) fila[0],
                        (String) fila[1],
                        ((Number) fila[2]).longValue(),
                        ((Number) fila[3]).longValue()
                ))
                .toList();

        return new ReporteAvanzadoResponseDto(promedioHoras, porTecnico);
    }
}

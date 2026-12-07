package campus.project.technova_solutions.report;

import campus.project.technova_solutions.enums.EstadoTicket;
import campus.project.technova_solutions.enums.Rol;
import campus.project.technova_solutions.exception.BadRequestException;
import campus.project.technova_solutions.ticket.Ticket;
import campus.project.technova_solutions.ticket.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ReportService {

    private static final List<Map.Entry<DayOfWeek, String>> DIAS_SEMANA = List.of(
            Map.entry(DayOfWeek.MONDAY, "Lun"),
            Map.entry(DayOfWeek.TUESDAY, "Mar"),
            Map.entry(DayOfWeek.WEDNESDAY, "Mié"),
            Map.entry(DayOfWeek.THURSDAY, "Jue"),
            Map.entry(DayOfWeek.FRIDAY, "Vie"),
            Map.entry(DayOfWeek.SATURDAY, "Sáb"),
            Map.entry(DayOfWeek.SUNDAY, "Dom")
    );

    private final TicketRepository ticketRepository;

    public ReportService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Transactional(readOnly = true)
    public ResumenDashboardResponseDto obtenerResumen(Long usuarioId, Rol rol, LocalDate from, LocalDate to, boolean all) {
        RangoFechas rango = resolverRango(from, to, all);

        if (rango == null) {
            return construirResumenPorRol(null, null, usuarioId, rol);
        }
        return construirResumenPorRolConRango(rango, usuarioId, rol);
    }

    private ResumenDashboardResponseDto construirResumenPorRol(LocalDate inicio, LocalDate fin, Long usuarioId, Rol rol) {
        if (rol == Rol.USER) {
            return mapearResumen(inicio, fin, ticketRepository.countByUsuarioSolicitanteId(usuarioId),
                    estado -> ticketRepository.countByUsuarioSolicitanteIdAndEstado(usuarioId, estado));
        }
        if (rol == Rol.TECHNICIAN) {
            return new ResumenDashboardResponseDto(
                    inicio, fin,
                    ticketRepository.countByTecnicoAsignadoId(usuarioId),
                    0L,
                    ticketRepository.countByTecnicoAsignadoIdAndEstado(usuarioId, EstadoTicket.ASIGNADA),
                    ticketRepository.countByTecnicoAsignadoIdAndEstado(usuarioId, EstadoTicket.EN_PROCESO),
                    ticketRepository.countByTecnicoAsignadoIdAndEstado(usuarioId, EstadoTicket.RESUELTA),
                    ticketRepository.countByTecnicoAsignadoIdAndEstado(usuarioId, EstadoTicket.CERRADA)
            );
        }
        return mapearResumen(inicio, fin, ticketRepository.count(), ticketRepository::countByEstado);
    }

    private ResumenDashboardResponseDto construirResumenPorRolConRango(RangoFechas rango, Long usuarioId, Rol rol) {
        LocalDateTime i = rango.inicioDt();
        LocalDateTime f = rango.finExclusivo();

        if (rol == Rol.USER) {
            return mapearResumen(rango.inicio(), rango.fin(),
                    ticketRepository.countByUsuarioSolicitanteIdAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(usuarioId, i, f),
                    estado -> ticketRepository.countByUsuarioSolicitanteIdAndEstadoAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(usuarioId, estado, i, f));
        }
        if (rol == Rol.TECHNICIAN) {
            return new ResumenDashboardResponseDto(
                    rango.inicio(), rango.fin(),
                    ticketRepository.countByTecnicoAsignadoIdAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(usuarioId, i, f),
                    0L,
                    ticketRepository.countByTecnicoAsignadoIdAndEstadoAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(usuarioId, EstadoTicket.ASIGNADA, i, f),
                    ticketRepository.countByTecnicoAsignadoIdAndEstadoAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(usuarioId, EstadoTicket.EN_PROCESO, i, f),
                    ticketRepository.countByTecnicoAsignadoIdAndEstadoAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(usuarioId, EstadoTicket.RESUELTA, i, f),
                    ticketRepository.countByTecnicoAsignadoIdAndEstadoAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(usuarioId, EstadoTicket.CERRADA, i, f)
            );
        }
        return mapearResumen(rango.inicio(), rango.fin(),
                ticketRepository.countByFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(i, f),
                estado -> ticketRepository.countByEstadoAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(estado, i, f));
    }

    private ResumenDashboardResponseDto mapearResumen(
            LocalDate inicio,
            LocalDate fin,
            long total,
            Function<EstadoTicket, Long> countByEstado) {
        return new ResumenDashboardResponseDto(
                inicio,
                fin,
                total,
                countByEstado.apply(EstadoTicket.ABIERTA),
                countByEstado.apply(EstadoTicket.ASIGNADA),
                countByEstado.apply(EstadoTicket.EN_PROCESO),
                countByEstado.apply(EstadoTicket.RESUELTA),
                countByEstado.apply(EstadoTicket.CERRADA)
        );
    }

    @Transactional(readOnly = true)
    public ReporteAvanzadoResponseDto obtenerReporteAvanzado(LocalDate from, LocalDate to, boolean all) {
        RangoFechas rango = resolverRango(from, to, all);

        List<Ticket> ticketsResueltos = (rango == null)
                ? ticketRepository.findByFechaResolucionIsNotNull()
                : ticketRepository.findByFechaResolucionIsNotNullAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(
                        rango.inicioDt(), rango.finExclusivo());

        List<Ticket> ticketsAsignados = (rango == null)
                ? ticketRepository.findByTecnicoAsignadoIsNotNull()
                : ticketRepository.findByTecnicoAsignadoIsNotNullAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(
                        rango.inicioDt(), rango.finExclusivo());

        double promedioGlobal = calcularPromedioHoras(ticketsResueltos);

        Map<Long, List<Ticket>> agrupadosPorTecnico = ticketsAsignados.stream()
                .collect(Collectors.groupingBy(t -> t.getTecnicoAsignado().getId()));

        List<EstadisticaTecnicoResponseDto> porTecnico = agrupadosPorTecnico.entrySet().stream()
                .map(entry -> construirEstadisticaTecnico(entry.getKey(), entry.getValue()))
                .sorted(Comparator.comparingLong(EstadisticaTecnicoResponseDto::cantidadAsignados).reversed()
                        .thenComparing(EstadisticaTecnicoResponseDto::nombreTecnico, String.CASE_INSENSITIVE_ORDER))
                .toList();

        return new ReporteAvanzadoResponseDto(
                rango != null ? rango.inicio() : null,
                rango != null ? rango.fin() : null,
                promedioGlobal,
                porTecnico,
                calcularResolucionSemanal()
        );
    }

    private List<ResolucionDiariaResponseDto> calcularResolucionSemanal() {
        LocalDate lunes = LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDateTime inicioSemana = lunes.atStartOfDay();
        LocalDateTime finSemana = lunes.plusWeeks(1).atStartOfDay();

        List<Ticket> ticketsSemana = ticketRepository
                .findByFechaResolucionGreaterThanEqualAndFechaResolucionLessThan(inicioSemana, finSemana);

        Map<DayOfWeek, List<Ticket>> porDia = ticketsSemana.stream()
                .filter(t -> (t.getEstado() == EstadoTicket.RESUELTA || t.getEstado() == EstadoTicket.CERRADA)
                        && t.getFechaCreacion() != null
                        && t.getFechaResolucion() != null
                        && !t.getFechaResolucion().isBefore(t.getFechaCreacion()))
                .collect(Collectors.groupingBy(t -> t.getFechaResolucion().toLocalDate().getDayOfWeek()));

        return DIAS_SEMANA.stream()
                .map(entry -> new ResolucionDiariaResponseDto(
                        entry.getValue(),
                        calcularPromedioHoras(porDia.getOrDefault(entry.getKey(), List.of()))
                ))
                .toList();
    }

    private RangoFechas resolverRango(LocalDate from, LocalDate to, boolean all) {
        if (all) {
            return null;
        }
        LocalDate hoy = LocalDate.now();
        LocalDate fechaInicio = (from != null) ? from : (to != null ? to.withDayOfMonth(1) : hoy.withDayOfMonth(1));
        LocalDate fechaFin = (to != null) ? to : hoy;

        if (fechaInicio.isAfter(fechaFin)) {
            throw new BadRequestException("La fecha inicial no puede ser posterior a la fecha final");
        }

        return new RangoFechas(fechaInicio, fechaFin, fechaInicio.atStartOfDay(), fechaFin.plusDays(1).atStartOfDay());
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

    private record RangoFechas(LocalDate inicio, LocalDate fin, LocalDateTime inicioDt, LocalDateTime finExclusivo) {}
}

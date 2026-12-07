package campus.project.technova_solutions.report;

import campus.project.technova_solutions.enums.EstadoTicket;
import campus.project.technova_solutions.enums.Rol;
import campus.project.technova_solutions.exception.BadRequestException;
import campus.project.technova_solutions.ticket.Ticket;
import campus.project.technova_solutions.ticket.TicketRepository;
import campus.project.technova_solutions.user.Usuario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReportServiceTest {

    @Mock
    private TicketRepository ticketRepository;

    @InjectMocks
    private ReportService reportService;

    private Usuario crearTecnico(Long id, String nombre) {
        Usuario u = new Usuario();
        ReflectionTestUtils.setField(u, "id", id);
        u.setNombre(nombre);
        return u;
    }

    private Ticket crearTicket(EstadoTicket estado, Usuario tecnico, LocalDateTime creacion, LocalDateTime resolucion) {
        Ticket t = new Ticket();
        t.setEstado(estado);
        t.setTecnicoAsignado(tecnico);
        t.setFechaCreacion(creacion);
        t.setFechaResolucion(resolucion);
        return t;
    }

    @Test
    void porDefectoUsaMesActualYCalculaPromedioPorTecnico() {
        Usuario tech1 = crearTecnico(1L, "José Ramírez");
        Usuario tech2 = crearTecnico(2L, "Carlos Méndez");

        LocalDateTime base = LocalDate.now().withDayOfMonth(1).atTime(8, 0);
        Ticket t1 = crearTicket(EstadoTicket.RESUELTA, tech1, base, base.plusHours(4));
        Ticket t2 = crearTicket(EstadoTicket.CERRADA, tech1, base, base.plusHours(8));
        Ticket t3 = crearTicket(EstadoTicket.EN_PROCESO, tech2, base, null);

        when(ticketRepository.findByFechaResolucionIsNotNullAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(any(), any()))
                .thenReturn(List.of(t1, t2));
        when(ticketRepository.findByTecnicoAsignadoIsNotNullAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(any(), any()))
                .thenReturn(List.of(t1, t2, t3));

        ReporteAvanzadoResponseDto reporte = reportService.obtenerReporteAvanzado(null, null, false);

        assertEquals(LocalDate.now().withDayOfMonth(1), reporte.fechaInicio());
        assertEquals(LocalDate.now(), reporte.fechaFin());
        assertEquals(6.0, reporte.promedioHorasResolucion());
        assertEquals(2, reporte.ticketsPorTecnico().size());

        EstadisticaTecnicoResponseDto est1 = reporte.ticketsPorTecnico().get(0);
        assertEquals(1L, est1.tecnicoId());
        assertEquals(2L, est1.cantidadAsignados());
        assertEquals(2L, est1.cantidadResueltos());
        assertEquals(6.0, est1.promedioHorasResolucion());

        EstadisticaTecnicoResponseDto est2 = reporte.ticketsPorTecnico().get(1);
        assertEquals(2L, est2.tecnicoId());
        assertEquals(1L, est2.cantidadAsignados());
        assertEquals(0L, est2.cantidadResueltos());
        assertEquals(0.0, est2.promedioHorasResolucion());
    }

    @Test
    void conAllTrueConsultaHistoricoCompletoSinFechas() {
        Usuario tech = crearTecnico(1L, "José Ramírez");
        LocalDateTime base = LocalDateTime.of(2026, 10, 5, 10, 0);
        Ticket t = crearTicket(EstadoTicket.RESUELTA, tech, base, base.plusHours(12));

        when(ticketRepository.findByFechaResolucionIsNotNull()).thenReturn(List.of(t));
        when(ticketRepository.findByTecnicoAsignadoIsNotNull()).thenReturn(List.of(t));

        ReporteAvanzadoResponseDto reporte = reportService.obtenerReporteAvanzado(null, null, true);

        assertNull(reporte.fechaInicio());
        assertNull(reporte.fechaFin());
        assertEquals(12.0, reporte.promedioHorasResolucion());
        assertEquals(1, reporte.ticketsPorTecnico().size());
        assertEquals(12.0, reporte.ticketsPorTecnico().get(0).promedioHorasResolucion());
    }

    @Test
    void rechazaRangoCuandoFechaInicialEsMayorQueFinal() {
        LocalDate from = LocalDate.of(2026, 12, 10);
        LocalDate to = LocalDate.of(2026, 12, 1);

        assertThrows(BadRequestException.class, () -> reportService.obtenerReporteAvanzado(from, to, false));
        assertThrows(BadRequestException.class, () -> reportService.obtenerResumen(1L, Rol.ADMIN, from, to, false));
        verifyNoInteractions(ticketRepository);
    }

    @Test
    void resumenPorDefectoUsaMesActualParaAdmin() {
        when(ticketRepository.countByFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(any(), any())).thenReturn(10L);
        when(ticketRepository.countByEstadoAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(any(), any(), any()))
                .thenReturn(2L);

        ResumenDashboardResponseDto resumen = reportService.obtenerResumen(1L, Rol.ADMIN, null, null, false);

        assertEquals(LocalDate.now().withDayOfMonth(1), resumen.fechaInicio());
        assertEquals(LocalDate.now(), resumen.fechaFin());
        assertEquals(10L, resumen.totalTickets());
        assertEquals(2L, resumen.ticketsAbiertos());
    }

    @Test
    void resumenConAllTrueConsultaHistoricoParaUsuario() {
        when(ticketRepository.countByUsuarioSolicitanteId(5L)).thenReturn(7L);
        when(ticketRepository.countByUsuarioSolicitanteIdAndEstado(5L, EstadoTicket.ABIERTA)).thenReturn(3L);

        ResumenDashboardResponseDto resumen = reportService.obtenerResumen(5L, Rol.USER, null, null, true);

        assertNull(resumen.fechaInicio());
        assertNull(resumen.fechaFin());
        assertEquals(7L, resumen.totalTickets());
        assertEquals(3L, resumen.ticketsAbiertos());
    }

    @Test
    void calculaResolucionSemanalPorDiaDeLunesADomingo() {
        LocalDate lunes = LocalDate.now().with(java.time.temporal.TemporalAdjusters.previousOrSame(java.time.DayOfWeek.MONDAY));
        LocalDateTime creacionLunes = lunes.atTime(8, 0);
        Ticket tLunes = crearTicket(EstadoTicket.RESUELTA, null, creacionLunes, creacionLunes.plusHours(4));

        LocalDateTime creacionMiercoles = lunes.plusDays(2).atTime(9, 0);
        Ticket tMiercoles = crearTicket(EstadoTicket.CERRADA, null, creacionMiercoles, creacionMiercoles.plusHours(6));

        when(ticketRepository.findByFechaResolucionGreaterThanEqualAndFechaResolucionLessThan(any(), any()))
                .thenReturn(List.of(tLunes, tMiercoles));

        ReporteAvanzadoResponseDto reporte = reportService.obtenerReporteAvanzado(null, null, true);

        assertEquals(7, reporte.resolucionSemanal().size());
        assertEquals("Lun", reporte.resolucionSemanal().get(0).dia());
        assertEquals(4.0, reporte.resolucionSemanal().get(0).horas());
        assertEquals(0.0, reporte.resolucionSemanal().get(1).horas());
        assertEquals("Mié", reporte.resolucionSemanal().get(2).dia());
        assertEquals(6.0, reporte.resolucionSemanal().get(2).horas());
        assertEquals("Dom", reporte.resolucionSemanal().get(6).dia());
    }
}

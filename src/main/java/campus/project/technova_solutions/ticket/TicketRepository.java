package campus.project.technova_solutions.ticket;

import campus.project.technova_solutions.enums.CategoriaTicket;
import campus.project.technova_solutions.enums.EstadoTicket;
import campus.project.technova_solutions.enums.PrioridadTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long>, JpaSpecificationExecutor<Ticket> {

    long countByEstado(EstadoTicket estado);

    long countByUsuarioSolicitanteId(Long usuarioSolicitanteId);

    long countByUsuarioSolicitanteIdAndEstado(Long usuarioSolicitanteId, EstadoTicket estado);

    long countByTecnicoAsignadoId(Long tecnicoAsignadoId);

    long countByTecnicoAsignadoIdAndEstado(Long tecnicoAsignadoId, EstadoTicket estado);

    long countByFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(
            LocalDateTime inicio,
            LocalDateTime finExclusivo);

    long countByEstadoAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(
            EstadoTicket estado,
            LocalDateTime inicio,
            LocalDateTime finExclusivo);

    long countByUsuarioSolicitanteIdAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(
            Long usuarioSolicitanteId,
            LocalDateTime inicio,
            LocalDateTime finExclusivo);

    long countByUsuarioSolicitanteIdAndEstadoAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(
            Long usuarioSolicitanteId,
            EstadoTicket estado,
            LocalDateTime inicio,
            LocalDateTime finExclusivo);

    long countByTecnicoAsignadoIdAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(
            Long tecnicoAsignadoId,
            LocalDateTime inicio,
            LocalDateTime finExclusivo);

    long countByTecnicoAsignadoIdAndEstadoAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(
            Long tecnicoAsignadoId,
            EstadoTicket estado,
            LocalDateTime inicio,
            LocalDateTime finExclusivo);

    List<Ticket> findByEstadoIn(List<EstadoTicket> estados);

    List<Ticket> findByFechaResolucionIsNotNull();

    List<Ticket> findByFechaResolucionIsNotNullAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(
            LocalDateTime inicio,
            LocalDateTime finExclusivo);

    List<Ticket> findByFechaResolucionGreaterThanEqualAndFechaResolucionLessThan(
            LocalDateTime inicio,
            LocalDateTime finExclusivo);

    List<Ticket> findByTecnicoAsignadoIsNotNull();

    List<Ticket> findByTecnicoAsignadoIsNotNullAndFechaCreacionGreaterThanEqualAndFechaCreacionLessThan(
            LocalDateTime inicio,
            LocalDateTime finExclusivo);

    @Query("""
            SELECT t.tecnicoAsignado.id, t.tecnicoAsignado.nombre,
                   COUNT(t),
                   SUM(CASE WHEN t.estado IN (
                       campus.project.technova_solutions.enums.EstadoTicket.RESUELTA,
                       campus.project.technova_solutions.enums.EstadoTicket.CERRADA
                   ) THEN 1 ELSE 0 END)
            FROM Ticket t
            WHERE t.tecnicoAsignado IS NOT NULL
            GROUP BY t.tecnicoAsignado.id, t.tecnicoAsignado.nombre
            """)
    List<Object[]> contarTicketsPorTecnico();
}

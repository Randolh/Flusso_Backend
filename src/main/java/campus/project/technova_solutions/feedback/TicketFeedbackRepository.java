package campus.project.technova_solutions.feedback;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketFeedbackRepository extends JpaRepository<TicketFeedback, Long> {

    boolean existsByTicketId(Long ticketId);

    @Query("""
            SELECT AVG(f.puntuacion) FROM TicketFeedback f
            WHERE f.ticket.tecnicoAsignado.id = :tecnicoId
            """)
    Double promedioPorTecnico(@Param("tecnicoId") Long tecnicoId);

    @Query("""
            SELECT COUNT(f) FROM TicketFeedback f
            WHERE f.ticket.tecnicoAsignado.id = :tecnicoId
            """)
    long contarPorTecnico(@Param("tecnicoId") Long tecnicoId);
}

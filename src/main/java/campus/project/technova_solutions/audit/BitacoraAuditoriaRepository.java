package campus.project.technova_solutions.audit;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BitacoraAuditoriaRepository extends JpaRepository<BitacoraAuditoria, Long> {

    @Query("""
            SELECT r FROM BitacoraAuditoria r
            WHERE (:tipoEntidad IS NULL OR r.tipoEntidad = :tipoEntidad)
              AND (:entidadId IS NULL OR r.entidadId = :entidadId)
            """)
    Page<BitacoraAuditoria> buscarFiltrados(
            @Param("tipoEntidad") String tipoEntidad,
            @Param("entidadId") Long entidadId,
            Pageable pageable);
}

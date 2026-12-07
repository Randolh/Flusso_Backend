package campus.project.technova_solutions.audit;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface BitacoraAuditoriaRepository extends JpaRepository<BitacoraAuditoria, Long> {

    @Query("""
            SELECT r FROM BitacoraAuditoria r
            WHERE (:tipoEntidad IS NULL OR r.tipoEntidad = :tipoEntidad)
              AND (:entidadId IS NULL OR r.entidadId = :entidadId)
              AND (:search IS NULL OR (
                    LOWER(r.accion) LIKE LOWER(CONCAT('%', :search, '%'))
                 OR LOWER(r.tipoEntidad) LIKE LOWER(CONCAT('%', :search, '%'))
                 OR LOWER(COALESCE(r.detalles, '')) LIKE LOWER(CONCAT('%', :search, '%'))
                 OR LOWER(r.usuario.nombre) LIKE LOWER(CONCAT('%', :search, '%'))
                 OR LOWER(r.usuario.email) LIKE LOWER(CONCAT('%', :search, '%'))
                 OR CAST(r.entidadId AS string) LIKE CONCAT('%', :search, '%')
              ))
              AND (:fechaInicio IS NULL OR r.fechaRegistro >= :fechaInicio)
              AND (:fechaFin IS NULL OR r.fechaRegistro < :fechaFin)
            """)
    Page<BitacoraAuditoria> buscarFiltrados(
            @Param("tipoEntidad") String tipoEntidad,
            @Param("entidadId") Long entidadId,
            @Param("search") String search,
            @Param("fechaInicio") LocalDateTime fechaInicio,
            @Param("fechaFin") LocalDateTime fechaFin,
            Pageable pageable);
}

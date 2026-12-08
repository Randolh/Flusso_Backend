
package campus.project.technova_solutions.user;

import campus.project.technova_solutions.user.Usuario;
import campus.project.technova_solutions.enums.Rol;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import campus.project.technova_solutions.enums.EstadoTicket;
import campus.project.technova_solutions.enums.Rol;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Usuario> findByRol(Rol rol);

    
    List<Usuario> findByRolAndActivoTrue(Rol rol);
    
    
    @Query("""
    SELECT u.id, COUNT(t.id)
    FROM Usuario u
    LEFT JOIN u.ticketsAsignados t
        ON t.estado IN :estados
    WHERE u.rol = :rol
      AND u.activo = true
    GROUP BY u.id
    ORDER BY COUNT(t.id) ASC, u.id ASC
    """)
List<Object[]> buscarTecnicosActivosPorMenorCarga(
    @Param("rol") Rol rol,
    @Param("estados") List<EstadoTicket> estados
);

}



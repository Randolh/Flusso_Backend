package campus.project.technova_solutions.audit;

import campus.project.technova_solutions.common.PaginaResponseDto;
import campus.project.technova_solutions.exception.BadRequestException;
import campus.project.technova_solutions.user.Usuario;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AuditoriaService {

    private final BitacoraAuditoriaRepository auditoriaRepository;

    public AuditoriaService(BitacoraAuditoriaRepository auditoriaRepository) {
        this.auditoriaRepository = auditoriaRepository;
    }

    @Transactional
    public void registrar(String accion, String tipoEntidad, Long entidadId, String detalles, Usuario usuario) {
        BitacoraAuditoria registro = new BitacoraAuditoria();
        registro.setAccion(accion);
        registro.setTipoEntidad(tipoEntidad);
        registro.setEntidadId(entidadId);
        registro.setDetalles(detalles);
        registro.setUsuario(usuario);
        auditoriaRepository.save(registro);
    }

    @Transactional(readOnly = true)
    public PaginaResponseDto<RegistroAuditoriaResponseDto> listarRegistros(
            String tipoEntidad, Long entidadId, String search, LocalDate date, int pagina, int tamanio) {
        if (pagina < 0 || tamanio < 1 || tamanio > 100) {
            throw new BadRequestException("Parámetros de paginación inválidos");
        }
        String tipoNormalizado = (tipoEntidad == null || tipoEntidad.isBlank()) ? null : tipoEntidad.trim();
        String busquedaNormalizada = (search == null || search.isBlank()) ? null : search.trim();
        LocalDateTime fechaInicio = date != null ? date.atStartOfDay() : null;
        LocalDateTime fechaFin = date != null ? date.plusDays(1).atStartOfDay() : null;

        var pageable = PageRequest.of(pagina, tamanio, Sort.by(Sort.Direction.DESC, "fechaRegistro"));
        Specification<BitacoraAuditoria> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (tipoNormalizado != null) {
                predicates.add(cb.equal(root.get("tipoEntidad"), tipoNormalizado));
            }
            if (entidadId != null) {
                predicates.add(cb.equal(root.get("entidadId"), entidadId));
            }
            if (busquedaNormalizada != null) {
                String patron = "%" + busquedaNormalizada.toLowerCase() + "%";
                var usuarioJoin = root.join("usuario");
                predicates.add(cb.or(
                        cb.like(cb.lower(root.get("accion")), patron),
                        cb.like(cb.lower(root.get("tipoEntidad")), patron),
                        cb.like(cb.lower(cb.coalesce(root.get("detalles"), "")), patron),
                        cb.like(cb.lower(usuarioJoin.get("nombre")), patron),
                        cb.like(cb.lower(usuarioJoin.get("email")), patron),
                        cb.like(root.get("entidadId").as(String.class), "%" + busquedaNormalizada + "%")
                ));
            }
            if (fechaInicio != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("fechaRegistro"), fechaInicio));
            }
            if (fechaFin != null) {
                predicates.add(cb.lessThan(root.get("fechaRegistro"), fechaFin));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return PaginaResponseDto.desde(auditoriaRepository
                .findAll(spec, pageable)
                .map(RegistroAuditoriaResponseDto::desde));
    }
}

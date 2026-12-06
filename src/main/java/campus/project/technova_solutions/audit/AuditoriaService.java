package campus.project.technova_solutions.audit;

import campus.project.technova_solutions.common.PaginaResponseDto;
import campus.project.technova_solutions.exception.BadRequestException;
import campus.project.technova_solutions.user.Usuario;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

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
        return PaginaResponseDto.desde(auditoriaRepository
                .buscarFiltrados(tipoNormalizado, entidadId, busquedaNormalizada, fechaInicio, fechaFin, pageable)
                .map(RegistroAuditoriaResponseDto::desde));
    }
}

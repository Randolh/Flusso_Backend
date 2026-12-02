package campus.project.technova_solutions.audit;

import campus.project.technova_solutions.common.PaginaResponseDto;
import campus.project.technova_solutions.exception.BadRequestException;
import campus.project.technova_solutions.user.Usuario;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
            String tipoEntidad, Long entidadId, int pagina, int tamanio) {
        if (pagina < 0 || tamanio < 1 || tamanio > 100) {
            throw new BadRequestException("Parámetros de paginación inválidos");
        }
        String tipoNormalizado = (tipoEntidad == null || tipoEntidad.isBlank()) ? null : tipoEntidad.trim();
        var pageable = PageRequest.of(pagina, tamanio, Sort.by(Sort.Direction.DESC, "fechaRegistro"));
        return PaginaResponseDto.desde(auditoriaRepository
                .buscarFiltrados(tipoNormalizado, entidadId, pageable)
                .map(RegistroAuditoriaResponseDto::desde));
    }
}

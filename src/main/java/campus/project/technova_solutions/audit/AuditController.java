package campus.project.technova_solutions.audit;

import campus.project.technova_solutions.common.PaginaResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/audit")
@Tag(name = "Auditoría", description = "Bitácora de asignaciones, reasignaciones y operaciones administrativas (solo ADMIN)")
public class AuditController {

    private final AuditoriaService auditoriaService;

    public AuditController(AuditoriaService auditoriaService) {
        this.auditoriaService = auditoriaService;
    }

    @Operation(summary = "Consultar bitácora de auditoría", description = "Lista registros paginados de auditoría ordenados del más reciente al más antiguo.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Bitácora obtenida correctamente"),
            @ApiResponse(responseCode = "400", description = "Parámetros de paginación inválidos"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado (requiere rol ADMIN)")
    })
    @GetMapping
    public ResponseEntity<PaginaResponseDto<RegistroAuditoriaResponseDto>> obtenerRegistros(
            @Parameter(description = "Filtrar por tipo de entidad, ej. TICKET") @RequestParam(required = false) String entityType,
            @Parameter(description = "Filtrar por ID de entidad") @RequestParam(required = false) Long entityId,
            @Parameter(description = "Buscar por usuario, acción, entidad o detalle") @RequestParam(required = false) String search,
            @Parameter(description = "Filtrar por fecha exacta (YYYY-MM-DD)") @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @Parameter(description = "Número de página (base 0)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Tamaño de página (1-100)") @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(auditoriaService.listarRegistros(entityType, entityId, search, date, page, size));
    }
}

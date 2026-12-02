package campus.project.technova_solutions.report;

import campus.project.technova_solutions.user.Usuario;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
@Tag(name = "Reportes", description = "Indicadores del dashboard y estadísticas avanzadas de desempeño")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @Operation(summary = "Obtener resumen del dashboard", description = "Devuelve el conteo real de tickets desde MySQL acotado al alcance del rol autenticado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Indicadores obtenidos correctamente"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido")
    })
    @GetMapping("/summary")
    public ResponseEntity<ResumenDashboardResponseDto> resumen(
            @RequestAttribute("usuarioActual") Usuario usuarioActual) {
        return ResponseEntity.ok(reportService.obtenerResumen(usuarioActual.getId(), usuarioActual.getRol()));
    }

    @Operation(summary = "Obtener estadísticas avanzadas", description = "Calcula el tiempo promedio de resolución en horas y la cantidad de tickets atendidos por cada técnico (solo ADMIN).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Estadísticas avanzadas obtenidas correctamente"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado (requiere rol ADMIN)")
    })
    @GetMapping("/advanced")
    public ResponseEntity<ReporteAvanzadoResponseDto> avanzado() {
        return ResponseEntity.ok(reportService.obtenerReporteAvanzado());
    }
}

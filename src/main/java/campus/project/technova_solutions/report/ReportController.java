package campus.project.technova_solutions.report;

import campus.project.technova_solutions.user.Usuario;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/reports")
@Tag(name = "Reportes", description = "Indicadores del dashboard y estadísticas avanzadas de desempeño")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @Operation(summary = "Obtener resumen del dashboard", description = "Devuelve el conteo real de tickets desde MySQL acotado al alcance del rol autenticado, filtrando por rango de fechas (por defecto el mes actual) o histórico completo con all=true.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Indicadores obtenidos correctamente"),
            @ApiResponse(responseCode = "400", description = "Rango de fechas inválido"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido")
    })
    @GetMapping("/summary")
    public ResponseEntity<ResumenDashboardResponseDto> resumen(
            @Parameter(hidden = true) @RequestAttribute("usuarioActual") Usuario usuarioActual,
            @Parameter(description = "Fecha inicial del rango (YYYY-MM-DD). Por defecto: primer día del mes actual", example = "2026-12-01")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @Parameter(description = "Fecha final del rango (YYYY-MM-DD). Por defecto: fecha actual", example = "2026-12-05")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            @Parameter(description = "Si es true, ignora el rango de fechas y devuelve el histórico completo", example = "false")
            @RequestParam(defaultValue = "false") boolean all) {
        return ResponseEntity.ok(reportService.obtenerResumen(usuarioActual.getId(), usuarioActual.getRol(), from, to, all));
    }

    @Operation(summary = "Obtener estadísticas avanzadas", description = "Calcula el tiempo promedio global y por técnico de resolución en horas, filtrando por rango de fechas (por defecto el mes actual) o histórico completo con all=true (solo ADMIN).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Estadísticas avanzadas obtenidas correctamente"),
            @ApiResponse(responseCode = "400", description = "Rango de fechas inválido"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado (requiere rol ADMIN)")
    })
    @GetMapping("/advanced")
    public ResponseEntity<ReporteAvanzadoResponseDto> avanzado(
            @Parameter(description = "Fecha inicial del rango (YYYY-MM-DD). Por defecto: primer día del mes actual", example = "2026-12-01")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @Parameter(description = "Fecha final del rango (YYYY-MM-DD). Por defecto: fecha actual", example = "2026-12-05")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            @Parameter(description = "Si es true, ignora el rango de fechas y devuelve el histórico completo", example = "false")
            @RequestParam(defaultValue = "false") boolean all) {
        return ResponseEntity.ok(reportService.obtenerReporteAvanzado(from, to, all));
    }
}

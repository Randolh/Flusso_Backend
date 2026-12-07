
package campus.project.technova_solutions.user;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Usuarios", description = "Consulta de perfil propio, técnicos activos y gestión de roles")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // GET: CONSULTAR PERFIL Y ROL ACTUAL DEL USUARIO AUTENTICADO
    @Operation(summary = "Consultar perfil propio", description = "Devuelve los datos del usuario autenticado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Perfil obtenido correctamente"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido")
    })
    @GetMapping("/me")
    public UserResponseDto obtenerPerfilActual(
            @Parameter(hidden = true) @RequestAttribute("usuarioActual") Usuario usuarioActual) {
        return new UserResponseDto(
                usuarioActual.getId(),
                usuarioActual.getNombre(),
                usuarioActual.getEmail(),
                usuarioActual.getRol(),
                usuarioActual.isActivo(),
               usuarioActual.getFechaCreacion()
        
                
        );
    }

    // GET: CONSULTAR TODOS LOS TÉCNICOS
    @Operation(summary = "Listar técnicos activos", description = "Devuelve los técnicos activos (solo ADMIN).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Técnicos obtenidos correctamente"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado (requiere rol ADMIN)")
    })
    @GetMapping("/technicians")
    public List<UserResponseDto> listarTecnicos() {

        return usuarioService.listarTecnicos()
                .stream()
                .map(usuario -> new UserResponseDto(
                        usuario.getId(),
                        usuario.getNombre(),
                        usuario.getEmail(),
                        usuario.getRol(),
                        usuario.isActivo(),
                        usuario.getFechaCreacion()
                ))
                .toList();
    }
    
        // GET: CONSULTAR TODOS LOS USUARIOS (SOLO ADMIN)
    @Operation(
            summary = "Listar todos los usuarios",
            description = "Devuelve todos los usuarios registrados para el panel de administración (solo ADMIN)."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuarios obtenidos correctamente"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado (requiere rol ADMIN)")
    })
    @GetMapping
    public List<UserResponseDto> listarUsuarios() {
        return usuarioService.listarUsuarios();
    }

    // POST: CREAR UN USUARIO CON ROL ESPECÍFICO (SOLO ADMIN)
    @Operation(summary = "Crear usuario", description = "Permite a un administrador crear un usuario con rol USER, TECHNICIAN o ADMIN y registra el evento en auditoría.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Usuario creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado (requiere rol ADMIN)"),
            @ApiResponse(responseCode = "409", description = "El correo electrónico ya está registrado")
    })
    @PostMapping
    public ResponseEntity<UserResponseDto> crearUsuario(
            @Valid @RequestBody CrearUsuarioAdminRequestDto request,
            @Parameter(hidden = true) @RequestAttribute("usuarioActual") Usuario adminActual) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(usuarioService.crearUsuarioPorAdmin(request, adminActual));
    }

    // PATCH: CAMBIAR EL ROL DE OTRO USUARIO (SOLO ADMIN)
    @Operation(summary = "Cambiar rol de un usuario", description = "Actualiza el rol de otro usuario y registra el cambio en auditoría (solo ADMIN).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Rol actualizado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado (requiere rol ADMIN)"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado"),
            @ApiResponse(responseCode = "409", description = "Un administrador no puede modificar su propio rol")
    })
    @PatchMapping("/{id}/role")
    public UserResponseDto cambiarRol(
            @Parameter(description = "ID del usuario a modificar") @PathVariable Long id,
            @Valid @RequestBody CambiarRolRequestDto request,
            @Parameter(hidden = true) @RequestAttribute("usuarioActual") Usuario adminActual) {
        return usuarioService.cambiarRol(id, request.rol(), adminActual);
    }

    // PATCH: ACTIVAR O DESACTIVAR LA CUENTA DE OTRO USUARIO (SOLO ADMIN)
    @Operation(summary = "Activar o desactivar usuario", description = "Cambia el estado activo/inactivo de otro usuario y registra el evento en auditoría (solo ADMIN).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Estado del usuario actualizado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado (requiere rol ADMIN)"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado"),
            @ApiResponse(responseCode = "409", description = "Un administrador no puede modificar el estado de su propia cuenta")
    })
    @PatchMapping("/{id}/status")
    public UserResponseDto cambiarEstado(
            @Parameter(description = "ID del usuario a modificar") @PathVariable Long id,
            @Valid @RequestBody CambiarEstadoUsuarioRequestDto request,
            @Parameter(hidden = true) @RequestAttribute("usuarioActual") Usuario adminActual) {
        return usuarioService.cambiarEstado(id, request.active(), adminActual);
    }
}

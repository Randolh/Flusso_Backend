
package campus.project.technova_solutions.user;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // GET: CONSULTAR PERFIL Y ROL ACTUAL DEL USUARIO AUTENTICADO
    @GetMapping("/me")
    public UserResponseDto obtenerPerfilActual(
            @RequestAttribute("usuarioActual") Usuario usuarioActual) {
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
}

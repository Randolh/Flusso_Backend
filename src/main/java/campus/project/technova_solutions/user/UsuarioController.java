
package campus.project.technova_solutions.user;

import org.springframework.web.bind.annotation.GetMapping;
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

    // GET: CONSULTAR TODOS LOS TÉCNICOS ACTIVOS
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

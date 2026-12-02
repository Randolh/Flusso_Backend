
package campus.project.technova_solutions.auth;

import campus.project.technova_solutions.exception.UnauthorizedException;
import campus.project.technova_solutions.security.JwtService;
import campus.project.technova_solutions.user.Usuario;
import campus.project.technova_solutions.user.UsuarioService;
import campus.project.technova_solutions.user.UsuarioRepository;
import campus.project.technova_solutions.user.UserResponseDto;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioService usuarioService;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    

    public AuthService(
            UsuarioService usuarioService,
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.usuarioService = usuarioService;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public UserResponseDto registrar(RegisterRequestDto request) {

        Usuario usuario = new Usuario();
        usuario.setNombre(request.getNombre().trim());
        usuario.setEmail(request.getEmail().trim().toLowerCase());
        usuario.setPassword(request.getPassword());

        Usuario usuarioRegistrado =
                usuarioService.registrarUsuario(usuario);

        return new UserResponseDto(
                usuarioRegistrado.getId(),
                usuarioRegistrado.getNombre(),
                usuarioRegistrado.getEmail(),
                usuarioRegistrado.getRol(),
                  usuarioRegistrado.isActivo(),
                usuarioRegistrado.getFechaCreacion()
        );
    }

    public AuthResponseDto login(LoginRequestDto request) {

        String email = request.getEmail().trim().toLowerCase();

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UnauthorizedException(
                                "Correo o contraseña incorrectos."
                        )
                );
        
          if (!usuario.isActivo()) {
            throw new IllegalArgumentException(
                    "Correo o contraseña incorrectos."
            );
        }

        if (!passwordEncoder.matches(
                request.getPassword(),
                usuario.getPassword())) {

            throw new UnauthorizedException(
                    "Correo o contraseña incorrectos."
            );
        }

        String token = jwtService.generarToken(usuario);

        return new AuthResponseDto(
                token,
                "Bearer",
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getRol()
        );
    }
}

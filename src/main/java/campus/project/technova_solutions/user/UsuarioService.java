
package campus.project.technova_solutions.user;

import campus.project.technova_solutions.enums.Rol;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Usuario> listarTecnicos() {
        return usuarioRepository.findByRolAndActivoTrue(Rol.TECHNICIAN);
    }

    public Usuario registrarUsuario(Usuario usuario) {

        String email = usuario.getEmail().trim().toLowerCase();

        if (usuarioRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "El correo electrónico ya está registrado."
            );
        }

        usuario.setEmail(email);

        usuario.setPassword(
                passwordEncoder.encode(usuario.getPassword())
        );

        usuario.setRol(Rol.USER);

        // Los usuarios registrados comienzan activos.
        usuario.setActivo(true);

        usuario.setFechaCreacion(LocalDateTime.now());

        return usuarioRepository.save(usuario);
    }
}

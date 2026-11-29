
package campus.project.technova_solutions.user;

import campus.project.technova_solutions.enums.Rol;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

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
        return usuarioRepository.findByRol(Rol.TECHNICIAN);
    }
    

    public Usuario registrarUsuario(Usuario usuario) {

        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new IllegalArgumentException(
                "El correo electrónico ya está registrado."
            );
        }

        usuario.setRol(Rol.USER);

        usuario.setPassword(
            passwordEncoder.encode(usuario.getPassword())
        );

        usuario.setFechaCreacion(LocalDateTime.now());

        return usuarioRepository.save(usuario);
    }
}


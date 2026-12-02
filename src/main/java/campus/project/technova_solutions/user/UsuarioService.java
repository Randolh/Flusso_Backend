
package campus.project.technova_solutions.user;

import campus.project.technova_solutions.exception.ConflictException;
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
            throw new ConflictException(
                    "El correo electrónico ya está registrado."
            );
        }

        usuario.setEmail(email);
        usuario.setPassword(
                passwordEncoder.encode(usuario.getPassword())
        );

        // El registro público siempre crea usuarios normales.
        usuario.setRol(Rol.USER);

         // Los usuarios registrados comienzan activos.
        usuario.setActivo(true);
        
        usuario.setFechaCreacion(LocalDateTime.now());

        return usuarioRepository.save(usuario);
    }
}

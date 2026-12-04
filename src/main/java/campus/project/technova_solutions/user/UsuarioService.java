
package campus.project.technova_solutions.user;

import campus.project.technova_solutions.audit.AuditoriaService;
import campus.project.technova_solutions.exception.ConflictException;
import campus.project.technova_solutions.exception.ResourceNotFoundException;
import campus.project.technova_solutions.enums.Rol;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuditoriaService auditoriaService;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          PasswordEncoder passwordEncoder,
                          AuditoriaService auditoriaService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.auditoriaService = auditoriaService;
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

    // Cambia el rol de otro usuario y registra el evento en auditoría.
    @Transactional
    public UserResponseDto cambiarRol(Long id, Rol nuevoRol, Usuario adminActual) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado con id: " + id
                ));

        // RF-01.32: un administrador no puede modificar su propio rol.
        if (usuario.getId().equals(adminActual.getId())) {
            throw new ConflictException("No puedes modificar tu propio rol");
        }

        Rol rolAnterior = usuario.getRol();
        usuario.setRol(nuevoRol);
        Usuario guardado = usuarioRepository.save(usuario);

        auditoriaService.registrar(
                "USER_ROLE_UPDATED",
                "USER",
                guardado.getId(),
                "Cambio de rol para " + guardado.getEmail() + ": " + rolAnterior + " -> " + nuevoRol,
                adminActual
        );

        return new UserResponseDto(
                guardado.getId(),
                guardado.getNombre(),
                guardado.getEmail(),
                guardado.getRol(),
                guardado.isActivo(),
                guardado.getFechaCreacion()
        );
    }

    // Activa o desactiva la cuenta de otro usuario y registra el evento en auditoría.
    @Transactional
    public UserResponseDto cambiarEstado(Long id, boolean active, Usuario adminActual) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado con id: " + id
                ));

        if (usuario.getId().equals(adminActual.getId())) {
            throw new ConflictException("No puedes modificar el estado de tu propia cuenta");
        }

        boolean estadoAnterior = usuario.isActivo();
        usuario.setActivo(active);
        Usuario guardado = usuarioRepository.save(usuario);

        auditoriaService.registrar(
                active ? "USER_ACTIVATED" : "USER_DEACTIVATED",
                "USER",
                guardado.getId(),
                "Cambio de estado para " + guardado.getEmail() + ": " + estadoAnterior + " -> " + active,
                adminActual
        );

        return new UserResponseDto(
                guardado.getId(),
                guardado.getNombre(),
                guardado.getEmail(),
                guardado.getRol(),
                guardado.isActivo(),
                guardado.getFechaCreacion()
        );
    }
}

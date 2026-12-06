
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
        return guardarNuevoUsuario(usuario, Rol.USER);
    }

    // Lista todos los usuarios para el panel de administración.
    @Transactional(readOnly = true)
    public List<UserResponseDto> listarUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }
    
    // Crea un usuario con rol específico desde el panel administrativo y lo registra en auditoría.
    @Transactional
    public UserResponseDto crearUsuarioPorAdmin(CrearUsuarioAdminRequestDto request, Usuario adminActual) {
        Usuario nuevo = new Usuario();
        nuevo.setNombre(request.nombre().trim());
        nuevo.setEmail(request.email());
        nuevo.setPassword(request.password());

        Usuario guardado = guardarNuevoUsuario(nuevo, request.rol());

        auditoriaService.registrar(
                "USER_CREATED",
                "USER",
                guardado.getId(),
                "Usuario creado por administrador: " + guardado.getEmail() + " (rol: " + guardado.getRol() + ")",
                adminActual
        );

        return toResponseDto(guardado);
    }

    private Usuario guardarNuevoUsuario(Usuario usuario, Rol rol) {
        String email = usuario.getEmail().trim().toLowerCase();

        if (usuarioRepository.existsByEmail(email)) {
            throw new ConflictException(
                    "El correo electrónico ya está registrado."
            );
        }

        usuario.setEmail(email);
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuario.setRol(rol);
        usuario.setActivo(true);
        usuario.setFechaCreacion(LocalDateTime.now());

        return usuarioRepository.save(usuario);
    }

    private UserResponseDto toResponseDto(Usuario usuario) {
        return new UserResponseDto(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getRol(),
                usuario.isActivo(),
                usuario.getFechaCreacion()
        );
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

package campus.project.technova_solutions.config;

import campus.project.technova_solutions.enums.Rol;
import campus.project.technova_solutions.user.Usuario;
import campus.project.technova_solutions.user.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class InicializadorDatos implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.seed.admin.name:Administrador Flusso}")
    private String adminNombre;
    @Value("${app.seed.admin.email:}")
    private String adminEmail;
    @Value("${app.seed.admin.password:}")
    private String adminPassword;

    @Value("${app.seed.tech.name:Carlos Méndez}")
    private String tecnicoNombre;
    @Value("${app.seed.tech.email:}")
    private String tecnicoEmail;
    @Value("${app.seed.tech.password:}")
    private String tecnicoPassword;

    public InicializadorDatos(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // Aprovisiona cuentas privilegiadas iniciales solo si vienen configuradas por propiedades o variables de entorno
        crearSiNoExiste(adminNombre, adminEmail, adminPassword, Rol.ADMIN);
        crearSiNoExiste(tecnicoNombre, tecnicoEmail, tecnicoPassword, Rol.TECHNICIAN);
    }

    private void crearSiNoExiste(String nombre, String email, String passwordPlano, Rol rol) {
        if (email == null || email.isBlank() || passwordPlano == null || passwordPlano.isBlank()) {
            return;
        }
        String emailNormalizado = email.trim().toLowerCase();
        if (usuarioRepository.existsByEmail(emailNormalizado)) {
            return;
        }
        Usuario usuario = new Usuario();
        usuario.setNombre(nombre == null || nombre.isBlank() ? rol.name() : nombre.trim());
        usuario.setEmail(emailNormalizado);
        usuario.setPassword(passwordEncoder.encode(passwordPlano));
        usuario.setRol(rol);
        usuario.setActivo(true);
        usuario.setFechaCreacion(LocalDateTime.now());
        usuarioRepository.save(usuario);
    }
}

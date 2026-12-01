
package campus.project.technova_solutions.comment;

import campus.project.technova_solutions.exception.BadRequestException;
import campus.project.technova_solutions.exception.ConflictException;
import campus.project.technova_solutions.exception.ForbiddenException;
import campus.project.technova_solutions.exception.ResourceNotFoundException;
import campus.project.technova_solutions.exception.UnauthorizedException;
import campus.project.technova_solutions.ticket.Ticket;
import campus.project.technova_solutions.ticket.TicketRepository;
import campus.project.technova_solutions.user.Usuario;
import campus.project.technova_solutions.enums.Rol;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class ComentarioService {

    private final ComentarioRepository comentarioRepository;
    private final TicketRepository ticketRepository;

    public ComentarioService(
            ComentarioRepository comentarioRepository,
            TicketRepository ticketRepository) {

        this.comentarioRepository = comentarioRepository;
        this.ticketRepository = ticketRepository;
    }

    // Obtiene los comentarios de un ticket, verificando
    // que el usuario tenga autorización para acceder.
    @Transactional(readOnly = true)
    public List<CommentResponseDto> listarComentarios(
            Long ticketId,
            Usuario usuarioActual) {

        Ticket ticket = buscarTicket(ticketId);

        verificarAcceso(ticket, usuarioActual);

        return comentarioRepository
                .findByTicketIdOrderByFechaCreacionAsc(ticketId)
                .stream()
                .map(this::convertirADto)
                .toList();
    }

    // Valida el contenido, verifica los permisos y
    // guarda el comentario asociado al ticket.
    @Transactional
    public CommentResponseDto crearComentario(
            Long ticketId,
            String contenido,
            Usuario usuarioActual) {

        validarContenido(contenido);

        Ticket ticket = buscarTicket(ticketId);

        verificarAcceso(ticket, usuarioActual);

        validarEstadoTicket(ticket);

        Comentario comentario = new Comentario();

        comentario.setContenido(contenido.trim());
        comentario.setTicket(ticket);
        comentario.setAutor(usuarioActual);
        comentario.setFechaCreacion(LocalDateTime.now());

        Comentario comentarioGuardado =
                comentarioRepository.save(comentario);

        return convertirADto(comentarioGuardado);
    }

    // Recupera el ticket solicitado.
    private Ticket buscarTicket(Long ticketId) {

        return ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "El ticket no existe."
                        )
                );
    }

    // Evita comentarios vacíos o compuestos únicamente
    // por espacios en blanco.
    private void validarContenido(String contenido) {

        if (contenido == null || contenido.trim().isEmpty()) {

            throw new BadRequestException(
                    "El comentario no puede estar vacío."
            );
        }
    }


    // Impide agregar comentarios a tickets cerrados.
    private void validarEstadoTicket(Ticket ticket) {

        if ("CERRADA".equals(ticket.getEstado())) {

            throw new ConflictException(
                    "No se pueden agregar comentarios a un ticket cerrado."
            );
        }
    }


    // Comprueba el acceso según el rol del usuario.
    private void verificarAcceso(
            Ticket ticket,
            Usuario usuarioActual) {

        if (usuarioActual == null) {

            throw new UnauthorizedException(
                    "Debes iniciar sesión."
            );
        }

        boolean tienePermiso = false;

        if (usuarioActual.getRol() == Rol.ADMIN) {

            // El administrador puede acceder a cualquier ticket.
            tienePermiso = true;

        } else if (usuarioActual.getRol() == Rol.USER) {

            // El usuario puede acceder únicamente a sus tickets.
            tienePermiso = ticket.getUsuarioSolicitante() != null
                    && Objects.equals(
                            ticket.getUsuarioSolicitante().getId(),
                            usuarioActual.getId()
                    );

        } else if (usuarioActual.getRol() == Rol.TECHNICIAN) {

            // El técnico puede acceder únicamente a sus tickets asignados.
            tienePermiso = ticket.getTecnicoAsignado() != null
                    && Objects.equals(
                            ticket.getTecnicoAsignado().getId(),
                            usuarioActual.getId()
                    );
        }

        if (!tienePermiso) {

            throw new ForbiddenException(
                    "No tienes permiso para acceder a este ticket."
            );
        }
    }


    // Devuelve únicamente los datos necesarios del comentario.
    private CommentResponseDto convertirADto(Comentario comentario) {

        return new CommentResponseDto(
                comentario.getId(),
                comentario.getContenido(),
                comentario.getTicket().getId(),
                comentario.getAutor().getId(),
                comentario.getAutor().getNombre(),
                comentario.getFechaCreacion()
        );
    }
}

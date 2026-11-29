
package campus.project.technova_solutions.comment;

import campus.project.technova_solutions.ticket.Ticket;
import campus.project.technova_solutions.ticket.TicketRepository;
import campus.project.technova_solutions.user.Usuario;
import campus.project.technova_solutions.enums.Rol;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class ComentarioService {

    private final ComentarioRepository comentarioRepository;
    private final TicketRepository ticketRepository;

    public ComentarioService(ComentarioRepository comentarioRepository,
                             TicketRepository ticketRepository) {

        this.comentarioRepository = comentarioRepository;
        this.ticketRepository = ticketRepository;
    }

    @Transactional(readOnly = true)
    public List<Comentario> listarComentarios(Long ticketId,
                                               Usuario usuarioActual) {

        Ticket ticket = buscarTicket(ticketId);

        verificarAcceso(ticket, usuarioActual);

        return comentarioRepository
                .findByTicketIdOrderByFechaCreacionAsc(ticketId);
    }


    @Transactional
    public Comentario crearComentario(Long ticketId,
                                      String contenido,
                                      Usuario usuarioActual) {

        if (contenido == null || contenido.trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El comentario no puede estar vacío."
            );
        }

        Ticket ticket = buscarTicket(ticketId);

        verificarAcceso(ticket, usuarioActual);

        if ("CERRADA".equals(ticket.getEstado())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No se pueden agregar comentarios a un ticket cerrado."
            );
        }

        Comentario comentario = new Comentario();

        comentario.setContenido(contenido.trim());
        comentario.setTicket(ticket);
        comentario.setAutor(usuarioActual);
        comentario.setFechaCreacion(LocalDateTime.now());

        return comentarioRepository.save(comentario);
    }


    private Ticket buscarTicket(Long ticketId) {

        return ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "El ticket no existe."
                ));
    }


    private void verificarAcceso(Ticket ticket,
                                 Usuario usuarioActual) {

        if (usuarioActual == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Debes iniciar sesión."
            );
        }

        boolean tienePermiso = false;

        if (usuarioActual.getRol() == Rol.ADMIN) {
            tienePermiso = true;
        }

        if (usuarioActual.getRol() == Rol.USER) {
            tienePermiso = ticket.getUsuarioSolicitante() != null
                    && Objects.equals(
                            ticket.getUsuarioSolicitante().getId(),
                            usuarioActual.getId()
                    );
        }

        if (usuarioActual.getRol() == Rol.TECHNICIAN) {
            tienePermiso = ticket.getTecnicoAsignado() != null
                    && Objects.equals(
                            ticket.getTecnicoAsignado().getId(),
                            usuarioActual.getId()
                    );
        }

        if (!tienePermiso) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "No tienes permiso para acceder a este ticket."
            );
        }
    }
}

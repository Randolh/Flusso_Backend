package campus.project.technova_solutions.feedback;

import campus.project.technova_solutions.enums.EstadoTicket;
import campus.project.technova_solutions.enums.Rol;
import campus.project.technova_solutions.exception.BadRequestException;
import campus.project.technova_solutions.exception.ConflictException;
import campus.project.technova_solutions.exception.ForbiddenException;
import campus.project.technova_solutions.exception.ResourceNotFoundException;
import campus.project.technova_solutions.ticket.Ticket;
import campus.project.technova_solutions.ticket.TicketRepository;
import campus.project.technova_solutions.user.Usuario;
import campus.project.technova_solutions.user.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TicketFeedbackService {

    private final TicketFeedbackRepository feedbackRepository;
    private final TicketRepository ticketRepository;
    private final UsuarioRepository usuarioRepository;

    public TicketFeedbackService(TicketFeedbackRepository feedbackRepository,
                                 TicketRepository ticketRepository,
                                 UsuarioRepository usuarioRepository) {
        this.feedbackRepository = feedbackRepository;
        this.ticketRepository = ticketRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public FeedbackResponseDto calificarTicket(Long ticketId, FeedbackRequestDto request, Usuario usuarioActual) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket no encontrado con id: " + ticketId));

        // Solo el USER que creó el ticket puede calificarlo
        if (usuarioActual.getRol() != Rol.USER
                || !ticket.getUsuarioSolicitante().getId().equals(usuarioActual.getId())) {
            throw new ForbiddenException("Solo el usuario creador del ticket puede calificarlo");
        }

        // Estado final: solo se califica un ticket CERRADA
        if (ticket.getEstado() != EstadoTicket.CERRADA) {
            throw new BadRequestException("Solo se pueden calificar tickets en estado CERRADA. Estado actual: "
                    + ticket.getEstado());
        }

        if (feedbackRepository.existsByTicketId(ticketId)) {
            throw new ConflictException("El ticket " + ticketId + " ya fue calificado");
        }

        String comentario = (request.comentario() == null || request.comentario().isBlank())
                ? null
                : request.comentario().trim();

        TicketFeedback guardado = feedbackRepository.save(
                new TicketFeedback(request.puntuacion(), comentario, ticket));
        return FeedbackResponseDto.desde(guardado);
    }

    @Transactional(readOnly = true)
    public PromedioCalificacionResponseDto promedioPorTecnico(Long tecnicoId) {
        Usuario tecnico = usuarioRepository.findById(tecnicoId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id: " + tecnicoId));

        if (tecnico.getRol() != Rol.TECHNICIAN) {
            throw new BadRequestException("El usuario con id " + tecnicoId + " no es un técnico");
        }

        Double promedio = feedbackRepository.promedioPorTecnico(tecnicoId);
        long total = feedbackRepository.contarPorTecnico(tecnicoId);
        double promedioRedondeado = promedio == null ? 0.0 : Math.round(promedio * 100.0) / 100.0;

        return new PromedioCalificacionResponseDto(tecnico.getId(), tecnico.getNombre(), promedioRedondeado, total);
    }
}

package campus.project.technova_solutions.feedback;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Calificación registrada para un ticket")
public record FeedbackResponseDto(
        @Schema(description = "ID de la calificación", example = "1")
        Long id,

        @Schema(description = "ID del ticket calificado", example = "10")
        Long ticketId,

        @Schema(description = "Calificación de 1 a 5", example = "5")
        Integer puntuacion,

        @Schema(description = "Comentario opcional", example = "Atención rápida y clara", nullable = true)
        String comentario,

        @Schema(description = "Fecha y hora de la calificación", example = "2026-12-08T10:15:30")
        LocalDateTime fechaCreacion
) {
    public static FeedbackResponseDto desde(TicketFeedback feedback) {
        return new FeedbackResponseDto(
                feedback.getId(),
                feedback.getTicket().getId(),
                feedback.getPuntuacion(),
                feedback.getComentario(),
                feedback.getFechaCreacion()
        );
    }
}

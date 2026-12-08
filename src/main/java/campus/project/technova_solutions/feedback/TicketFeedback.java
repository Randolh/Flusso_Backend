package campus.project.technova_solutions.feedback;

import campus.project.technova_solutions.ticket.Ticket;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ticket_feedback",
        uniqueConstraints = @UniqueConstraint(name = "uk_feedback_ticket", columnNames = "ticket_id"))
public class TicketFeedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Calificación de la atención recibida (1 a 5)
    @Column(nullable = false)
    private Integer puntuacion;

    @Column(length = 500)
    private String comentario;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    // Un ticket solo puede tener una calificación: la FK es única y obligatoria
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ticket_id", nullable = false, unique = true,
            foreignKey = @ForeignKey(name = "fk_feedback_ticket"))
    private Ticket ticket;

    public TicketFeedback() {
    }

    public TicketFeedback(Integer puntuacion, String comentario, Ticket ticket) {
        this.puntuacion = puntuacion;
        this.comentario = comentario;
        this.ticket = ticket;
    }

    @PrePersist
    protected void onCreate() {
        if (this.fechaCreacion == null) {
            this.fechaCreacion = LocalDateTime.now();
        }
    }

    public Long getId() {
        return id;
    }

    public Integer getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(Integer puntuacion) {
        this.puntuacion = puntuacion;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }
}

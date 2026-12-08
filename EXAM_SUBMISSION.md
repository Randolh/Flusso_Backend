# EXAM SUBMISSION — Calificación de tickets (TicketFeedback)

**Rama:** `feature/ticket-feedback-exam` (creada desde `develop`)
**Paquete base:** `src/main/java/campus/project/technova_solutions`

## Archivos creados

| Archivo | Descripción |
|---|---|
| `feedback/TicketFeedback.java` | Entidad JPA: `id`, `puntuacion`, `comentario` (opcional, máx. 500), `fechaCreacion` (`@PrePersist`) y relación `@OneToOne` con `Ticket` (FK `ticket_id` obligatoria y única). |
| `feedback/TicketFeedbackRepository.java` | `existsByTicketId`, promedio (`AVG`) y conteo de calificaciones por técnico asignado. |
| `feedback/FeedbackRequestDto.java` | DTO de entrada con `@NotNull`, `@Min(1)`, `@Max(5)` y `@Size(max = 500)`. |
| `feedback/FeedbackResponseDto.java` | DTO de salida de la calificación registrada. |
| `feedback/PromedioCalificacionResponseDto.java` | DTO con `tecnicoId`, `tecnicoNombre`, `promedioCalificacion` (`Double`) y `totalTicketsCalificados`. |
| `feedback/TicketFeedbackService.java` | Reglas de negocio: propietario, estado `CERRADA`, calificación única y cálculo del promedio. |
| `feedback/TicketFeedbackController.java` | Expone los dos endpoints con validación `@Valid` y documentación OpenAPI. |
| `EXAM_SUBMISSION.md` | Este documento. |

## Archivos modificados

| Archivo | Cambio |
|---|---|
| `security/SecurityConfig.java` | `/api/technicians/**` restringido a `hasRole("ADMIN")`. |
| `exception/GlobalExceptionHandler.java` | Nuevo handler `DataIntegrityViolationException` → **409 Conflict** (respaldo ante calificaciones duplicadas concurrentes por la restricción UNIQUE). |

## Endpoints implementados

### `POST /api/tickets/{id}/feedback`

- **Acceso:** usuario autenticado con rol `USER` que sea el **creador** del ticket.
- **Body:**
  ```json
  { "puntuacion": 5, "comentario": "Atención rápida y clara" }
  ```
- **Respuestas:**

| Código | Caso |
|---|---|
| 201 Created | Calificación registrada. |
| 400 Bad Request | `puntuacion` nula o fuera de 1–5, `comentario` > 500 caracteres, o el ticket **no** está en estado `CERRADA`. |
| 401 Unauthorized | Sin token o token inválido. |
| 403 Forbidden | El usuario no es el USER creador del ticket. |
| 404 Not Found | El ticket no existe. |
| 409 Conflict | El ticket ya fue calificado. |

### `GET /api/technicians/{id}/promedio-calificacion`

- **Acceso:** solo `ADMIN`.
- **Respuesta 200:**
  ```json
  {
    "tecnicoId": 2,
    "tecnicoNombre": "Carlos Gómez",
    "promedioCalificacion": 4.5,
    "totalTicketsCalificados": 8
  }
  ```
  Si el técnico no tiene calificaciones: `promedioCalificacion = 0.0` y `totalTicketsCalificados = 0`.
- **Errores:** 400 (el usuario no es técnico), 401, 403 (no ADMIN), 404 (usuario no existe).

## Manejo de errores

Todos los errores pasan por `GlobalExceptionHandler` (`@RestControllerAdvice`) con el formato estándar `ErrorResponse`:

```json
{
  "timestamp": "2026-12-08T10:15:30",
  "status": 400,
  "error": "Bad Request",
  "message": "Error de validación en los datos enviados",
  "path": "/api/tickets/10/feedback",
  "details": ["puntuacion: La puntuación máxima es 5"]
}
```

## Integridad referencial

- `ticket_feedback.ticket_id` es `NOT NULL`, `UNIQUE` (`uk_feedback_ticket`) y FK a `tickets` (`fk_feedback_ticket`): un feedback no puede existir sin ticket y un ticket no puede tener más de una calificación, garantizado también a nivel de base de datos.

## Commits (Conventional Commits)

1. `feat(feedback): add TicketFeedback entity with unique OneToOne relation to Ticket`
2. `feat(feedback): add endpoints to rate closed tickets and get technician average rating`
3. `feat(exception): handle DataIntegrityViolationException as 409 Conflict`
4. `docs(exam): add EXAM_SUBMISSION.md`

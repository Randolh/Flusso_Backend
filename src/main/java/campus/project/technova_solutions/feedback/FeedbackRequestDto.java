package campus.project.technova_solutions.feedback;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos para calificar la atención de un ticket cerrado")
public record FeedbackRequestDto(

        @NotNull(message = "La puntuación es obligatoria")
        @Min(value = 1, message = "La puntuación mínima es 1")
        @Max(value = 5, message = "La puntuación máxima es 5")
        @Schema(description = "Calificación de 1 a 5", example = "5", minimum = "1", maximum = "5",
                requiredMode = Schema.RequiredMode.REQUIRED)
        Integer puntuacion,

        @Size(max = 500, message = "El comentario no puede superar los 500 caracteres")
        @Schema(description = "Comentario opcional sobre la atención", example = "Atención rápida y clara",
                maxLength = 500, nullable = true)
        String comentario
) {}

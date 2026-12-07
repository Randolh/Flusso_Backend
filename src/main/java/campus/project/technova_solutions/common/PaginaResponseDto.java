package campus.project.technova_solutions.common;

import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.domain.Page;

import java.util.List;

@Schema(description = "Contenedor genérico para respuestas paginadas")
public record PaginaResponseDto<T>(
        @Schema(description = "Elementos de la página actual")
        List<T> contenido,
        @Schema(description = "Número de página actual (base 0)", example = "0")
        int pagina,
        @Schema(description = "Cantidad de elementos por página", example = "10")
        int tamanio,
        @Schema(description = "Total de registros encontrados", example = "25")
        long totalElementos,
        @Schema(description = "Total de páginas disponibles", example = "3")
        int totalPaginas
) {
    public static <T> PaginaResponseDto<T> desde(Page<T> paginaSpring) {
        return new PaginaResponseDto<>(
                paginaSpring.getContent(),
                paginaSpring.getNumber(),
                paginaSpring.getSize(),
                paginaSpring.getTotalElements(),
                paginaSpring.getTotalPages()
        );
    }
}

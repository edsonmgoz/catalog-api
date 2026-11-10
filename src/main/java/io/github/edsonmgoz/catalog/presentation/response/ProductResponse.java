package io.github.edsonmgoz.catalog.presentation.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.Instant;

@Schema(description = "Producto devuelto por la API")
public record ProductResponse(

        @Schema(description = "Identificador único", example = "1")
        Long id,

        @Schema(description = "Nombre del producto", example = "Teclado mecánico")
        String name,

        @Schema(description = "Descripción opcional", example = "Teclado mecánico con distribución en español")
        String description,

        @Schema(description = "Precio unitario", example = "120.00")
        BigDecimal price,

        @Schema(description = "Unidades disponibles", example = "25")
        Integer stock,

        @Schema(description = "Indica si el producto está activo", example = "true")
        boolean active,

        @Schema(description = "Fecha de creación en UTC", example = "2026-11-24T23:00:00Z")
        Instant createdAt,

        @Schema(description = "Fecha de la última actualización en UTC", example = "2026-11-24T23:00:00Z")
        Instant updatedAt
) {
}

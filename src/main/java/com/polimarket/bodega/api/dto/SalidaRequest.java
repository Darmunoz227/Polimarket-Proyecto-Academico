package com.polimarket.bodega.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record SalidaRequest(
        @NotNull Integer idProducto,
        @NotNull @Min(1) Integer cantidad
) {
}

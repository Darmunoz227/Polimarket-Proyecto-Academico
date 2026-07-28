package com.polimarket.ventas.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record VentaItemRequest(
        @NotNull @Min(1) Integer idProducto,
        @NotNull @Min(1) Integer cantidad
) {
}

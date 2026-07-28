package com.polimarket.entregas.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EntregaRequest(
        @NotNull @Min(1) Integer idVenta,
        @NotBlank String direccion
) {
}

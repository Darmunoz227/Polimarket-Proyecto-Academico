package com.polimarket.ventas.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record VentaRequest(
        @NotNull @Min(1) Integer idVendedor,
        @NotNull @Min(1) Integer idCliente,
        @NotEmpty List<@Valid VentaItemRequest> items
) {
}

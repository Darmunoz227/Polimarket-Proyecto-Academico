package com.polimarket.rrhh.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record AutorizarRequest(
        @NotNull @Min(1) Integer idVendedor,
        @NotNull @Min(1) Integer idEmpleado
) {
}

package com.polimarket.proveedores.api.dto;

import com.polimarket.common.dto.ItemDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record AbastecimientoRequest(
        @NotNull @Min(1) Integer idProveedor,
        @NotEmpty List<@Valid ItemDTO> items
) {
}

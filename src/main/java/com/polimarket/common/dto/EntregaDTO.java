package com.polimarket.common.dto;

import java.time.LocalDate;

public record EntregaDTO(
        int idEntrega,
        int idVenta,
        LocalDate fecha,
        String direccion,
        String estado
) {
}

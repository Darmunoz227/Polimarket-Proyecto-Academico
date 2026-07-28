package com.polimarket.common.dto;

import java.time.LocalDate;
import java.util.List;

public record VentaDTO(
        int idVenta,
        int idVendedor,
        int idCliente,
        LocalDate fecha,
        double total,
        String estado,
        List<ItemDTO> items
) {
}

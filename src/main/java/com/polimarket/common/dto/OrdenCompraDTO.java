package com.polimarket.common.dto;

import java.time.LocalDate;
import java.util.List;

public record OrdenCompraDTO(
        int idOrden,
        int idProveedor,
        LocalDate fecha,
        String estado,
        List<ItemDTO> items
) {
}

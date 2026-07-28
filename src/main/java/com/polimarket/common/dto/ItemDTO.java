package com.polimarket.common.dto;

public record ItemDTO(
        int idProducto,
        int cantidad,
        double precioUnit,
        double subtotal
) {
}

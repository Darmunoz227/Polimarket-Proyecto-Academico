package com.polimarket.common.dto;

public record ProductoDTO(
        int idProducto,
        String nombre,
        double precioUnit,
        int stock,
        int stockMinimo
) {
}

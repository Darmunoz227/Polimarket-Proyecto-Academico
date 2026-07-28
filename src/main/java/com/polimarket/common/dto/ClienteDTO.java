package com.polimarket.common.dto;

public record ClienteDTO(
        int idCliente,
        String nombre,
        String direccion,
        String telefono
) {
}

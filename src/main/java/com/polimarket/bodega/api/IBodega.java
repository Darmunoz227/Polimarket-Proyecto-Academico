package com.polimarket.bodega.api;

import com.polimarket.common.dto.ProductoDTO;

import java.util.List;

public interface IBodega {

    boolean verificarDisponibilidad(int idProducto, int cantidad);

    int consultarStock(int idProducto);

    boolean registrarSalida(int idProducto, int cantidad);

    boolean registrarEntrada(int idProducto, int cantidad);

    List<ProductoDTO> consultarProductos();
}

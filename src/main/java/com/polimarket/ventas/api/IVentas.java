package com.polimarket.ventas.api;

import com.polimarket.common.dto.ClienteDTO;
import com.polimarket.common.dto.ItemDTO;
import com.polimarket.common.dto.ProductoDTO;
import com.polimarket.common.dto.VentaDTO;

import java.util.List;

public interface IVentas {

    List<ClienteDTO> consultarClientes();

    List<ProductoDTO> consultarProductos();

    VentaDTO registrarVenta(int idVendedor, int idCliente, List<ItemDTO> items);
}

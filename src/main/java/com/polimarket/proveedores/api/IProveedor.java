package com.polimarket.proveedores.api;

import com.polimarket.common.dto.OrdenCompraDTO;
import com.polimarket.common.dto.ProveedorDTO;
import com.polimarket.common.dto.ItemDTO;

import java.util.List;

public interface IProveedor {

    OrdenCompraDTO registrarAbastecimiento(int idProveedor, List<ItemDTO> items);

    List<ProveedorDTO> consultarProveedores(int idProducto);
}

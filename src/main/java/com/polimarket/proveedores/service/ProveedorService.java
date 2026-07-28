package com.polimarket.proveedores.service;

import com.polimarket.bodega.api.IBodega;
import com.polimarket.common.dto.ItemDTO;
import com.polimarket.common.dto.OrdenCompraDTO;
import com.polimarket.common.dto.ProveedorDTO;
import com.polimarket.proveedores.api.IProveedor;
import com.polimarket.proveedores.domain.DetalleOrdenCompra;
import com.polimarket.proveedores.domain.EstadoOC;
import com.polimarket.proveedores.domain.OrdenCompra;
import com.polimarket.proveedores.repository.OrdenCompraRepository;
import com.polimarket.proveedores.repository.ProveedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class ProveedorService implements IProveedor {

    private final ProveedorRepository proveedorRepository;
    private final OrdenCompraRepository ordenCompraRepository;
    private final IBodega iBodega;

    @Autowired
    public ProveedorService(
            ProveedorRepository proveedorRepository,
            OrdenCompraRepository ordenCompraRepository,
            IBodega iBodega
    ) {
        this.proveedorRepository = proveedorRepository;
        this.ordenCompraRepository = ordenCompraRepository;
        this.iBodega = iBodega;
    }

    @Override
    @Transactional
    public OrdenCompraDTO registrarAbastecimiento(int idProveedor, List<ItemDTO> items) {
        OrdenCompra orden = new OrdenCompra();
        orden.setIdProveedor(idProveedor);
        orden.setFecha(LocalDate.now());
        orden.setEstado(EstadoOC.RECIBIDA);

        double totalCostos = 0.0;
        for (ItemDTO item : items) {
            orden.getDetalles().add(new DetalleOrdenCompra(item.idProducto(), item.cantidad(), item.precioUnit()));
            totalCostos += item.precioUnit() * item.cantidad();
            iBodega.registrarEntrada(item.idProducto(), item.cantidad());
        }

        OrdenCompra guardada = ordenCompraRepository.save(orden);

        return new OrdenCompraDTO(
                guardada.getIdOrden(),
                guardada.getIdProveedor(),
                guardada.getFecha(),
                guardada.getEstado().name(),
                items
        );
    }

    @Override
    public List<ProveedorDTO> consultarProveedores(int idProducto) {
        return proveedorRepository.findAll().stream()
                .map(proveedor -> new ProveedorDTO(
                        proveedor.getIdProveedor(),
                        proveedor.getNombre(),
                        proveedor.getContacto()
                ))
                .toList();
    }
}

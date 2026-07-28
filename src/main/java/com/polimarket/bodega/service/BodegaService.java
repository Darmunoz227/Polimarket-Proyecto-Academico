package com.polimarket.bodega.service;

import com.polimarket.bodega.api.IBodega;
import com.polimarket.bodega.domain.MovimientoInventario;
import com.polimarket.bodega.domain.Producto;
import com.polimarket.bodega.domain.TipoMov;
import com.polimarket.bodega.repository.MovimientoInventarioRepository;
import com.polimarket.bodega.repository.ProductoRepository;
import com.polimarket.common.dto.ProductoDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BodegaService implements IBodega {

    private final ProductoRepository productoRepository;
    private final MovimientoInventarioRepository movimientoInventarioRepository;

    public BodegaService(
            ProductoRepository productoRepository,
            MovimientoInventarioRepository movimientoInventarioRepository
    ) {
        this.productoRepository = productoRepository;
        this.movimientoInventarioRepository = movimientoInventarioRepository;
    }

    @Override
    public boolean verificarDisponibilidad(int idProducto, int cantidad) {
        if (cantidad <= 0) {
            return false;
        }

        return productoRepository.findById(idProducto)
                .map(producto -> producto.getStock() >= cantidad)
                .orElse(false);
    }

    @Override
    public int consultarStock(int idProducto) {
        return productoRepository.findById(idProducto)
                .map(Producto::getStock)
                .orElse(0);
    }

    @Override
    @Transactional
    public boolean registrarSalida(int idProducto, int cantidad) {
        if (cantidad <= 0) {
            return false;
        }

        Producto producto = productoRepository.findById(idProducto).orElse(null);
        if (producto == null || producto.getStock() < cantidad) {
            return false;
        }

        producto.setStock(producto.getStock() - cantidad);
        productoRepository.save(producto);

        MovimientoInventario movimiento = new MovimientoInventario(
                idProducto,
                TipoMov.SALIDA,
                cantidad,
                LocalDate.now()
        );
        movimientoInventarioRepository.save(movimiento);

        return true;
    }

    @Override
    @Transactional
    public boolean registrarEntrada(int idProducto, int cantidad) {
        if (cantidad <= 0) {
            return false;
        }

        Producto producto = productoRepository.findById(idProducto).orElse(null);
        if (producto == null) {
            return false;
        }

        producto.setStock(producto.getStock() + cantidad);
        productoRepository.save(producto);

        MovimientoInventario movimiento = new MovimientoInventario(
                idProducto,
                TipoMov.ENTRADA,
                cantidad,
                LocalDate.now()
        );
        movimientoInventarioRepository.save(movimiento);

        return true;
    }

    @Override
    public List<ProductoDTO> consultarProductos() {
        return productoRepository.findAll().stream()
                .map(producto -> new ProductoDTO(
                        producto.getIdProducto(),
                        producto.getNombre(),
                        producto.getPrecioUnit(),
                        producto.getStock(),
                        producto.getStockMinimo()
                ))
                .toList();
    }
}

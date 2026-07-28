package com.polimarket.ventas.service;

import com.polimarket.bodega.api.IBodega;
import com.polimarket.common.dto.ClienteDTO;
import com.polimarket.common.dto.ItemDTO;
import com.polimarket.common.dto.ProductoDTO;
import com.polimarket.common.dto.VentaDTO;
import com.polimarket.rrhh.api.IAutorizacion;
import com.polimarket.ventas.api.IVentas;
import com.polimarket.ventas.domain.Cliente;
import com.polimarket.ventas.domain.DetalleVenta;
import com.polimarket.ventas.domain.EstadoVenta;
import com.polimarket.ventas.domain.Venta;
import com.polimarket.ventas.repository.ClienteRepository;
import com.polimarket.ventas.repository.VendedorRepository;
import com.polimarket.ventas.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class VentasService implements IVentas {

    private final VentaRepository ventaRepository;
    private final ClienteRepository clienteRepository;
    private final VendedorRepository vendedorRepository;
    private final IBodega iBodega;
    private final IAutorizacion iAutorizacion;

    @Autowired
    public VentasService(
            VentaRepository ventaRepository,
            ClienteRepository clienteRepository,
            VendedorRepository vendedorRepository,
            IBodega iBodega,
            IAutorizacion iAutorizacion
    ) {
        this.ventaRepository = ventaRepository;
        this.clienteRepository = clienteRepository;
        this.vendedorRepository = vendedorRepository;
        this.iBodega = iBodega;
        this.iAutorizacion = iAutorizacion;
    }

    @Override
    public List<ClienteDTO> consultarClientes() {
        return clienteRepository.findAll().stream()
                .map(cliente -> new ClienteDTO(
                        cliente.getIdCliente(),
                        cliente.getNombre(),
                        cliente.getDireccion(),
                        cliente.getTelefono()
                ))
                .toList();
    }

    @Override
    public List<ProductoDTO> consultarProductos() {
        return iBodega.consultarProductos();
    }

    @Override
    @Transactional
    public VentaDTO registrarVenta(int idVendedor, int idCliente, List<ItemDTO> items) {
        if (!iAutorizacion.estaAutorizado(idVendedor)) {
            throw new VendedorNoAutorizadoException("Vendedor no autorizado para registrar ventas");
        }

        if (!vendedorRepository.existsById(idVendedor)) {
            throw new IllegalArgumentException("Vendedor no existe");
        }

        Cliente cliente = clienteRepository.findById(idCliente)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no existe"));

        for (ItemDTO item : items) {
            if (!iBodega.verificarDisponibilidad(item.idProducto(), item.cantidad())) {
                throw new StockInsuficienteException(
                        "Stock insuficiente para producto " + item.idProducto()
                );
            }
        }

        Map<Integer, ProductoDTO> productosPorId = new HashMap<>();
        for (ProductoDTO producto : iBodega.consultarProductos()) {
            productosPorId.put(producto.idProducto(), producto);
        }

        Venta venta = new Venta();
        venta.setIdVendedor(idVendedor);
        venta.setIdCliente(cliente.getIdCliente());
        venta.setFecha(LocalDate.now());
        venta.setEstado(EstadoVenta.REGISTRADA);

        double total = 0.0;
        for (ItemDTO item : items) {
            ProductoDTO producto = productosPorId.get(item.idProducto());
            if (producto == null) {
                throw new StockInsuficienteException("Producto no encontrado: " + item.idProducto());
            }

            double precioUnit = producto.precioUnit();
            double subtotal = precioUnit * item.cantidad();

            DetalleVenta detalle = new DetalleVenta(item.idProducto(), item.cantidad(), precioUnit, subtotal);
            venta.getDetalles().add(detalle);
            total += subtotal;
        }

        venta.setTotal(total);
        Venta guardada = ventaRepository.save(venta);

        for (ItemDTO item : items) {
            boolean salidaRegistrada = iBodega.registrarSalida(item.idProducto(), item.cantidad());
            if (!salidaRegistrada) {
                throw new StockInsuficienteException(
                        "No fue posible registrar la salida de stock para producto " + item.idProducto()
                );
            }
        }

        List<ItemDTO> detalles = guardada.getDetalles().stream()
                .map(detalle -> new ItemDTO(
                        detalle.getIdProducto(),
                        detalle.getCantidad(),
                        detalle.getPrecioUnit(),
                        detalle.getSubtotal()
                ))
                .toList();

        return new VentaDTO(
                guardada.getIdVenta(),
                guardada.getIdVendedor(),
                guardada.getIdCliente(),
                guardada.getFecha(),
                guardada.getTotal(),
                guardada.getEstado().name(),
                detalles
        );
    }
}

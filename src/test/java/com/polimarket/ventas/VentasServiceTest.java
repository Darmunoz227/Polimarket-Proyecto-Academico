package com.polimarket.ventas;

import com.polimarket.bodega.repository.ProductoRepository;
import com.polimarket.common.dto.ItemDTO;
import com.polimarket.common.dto.VentaDTO;
import com.polimarket.rrhh.api.IAutorizacion;
import com.polimarket.rrhh.repository.AutorizacionRepository;
import com.polimarket.rrhh.repository.EmpleadoRRHHRepository;
import com.polimarket.ventas.api.IVentas;
import com.polimarket.ventas.repository.VentaRepository;
import com.polimarket.ventas.service.StockInsuficienteException;
import com.polimarket.ventas.service.VendedorNoAutorizadoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class VentasServiceTest {

    @Autowired
    private IVentas ventas;

    @Autowired
    private IAutorizacion autorizacion;

    @Autowired
    private EmpleadoRRHHRepository empleadoRRHHRepository;

    @Autowired
    private AutorizacionRepository autorizacionRepository;

    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    private int idEmpleado;

    @BeforeEach
    void setUp() {
        ventaRepository.deleteAll();
        autorizacionRepository.deleteAll();

        idEmpleado = empleadoRRHHRepository.findAll().stream()
                .findFirst()
                .orElseThrow()
                .getIdEmpleado();

        productoRepository.findById(1).ifPresent(producto -> {
            producto.setStock(100);
            productoRepository.save(producto);
        });

        productoRepository.findById(2).ifPresent(producto -> {
            producto.setStock(10);
            productoRepository.save(producto);
        });
    }

    @Test
    void ventaFelizRegistraTotalYDescuentaStock() {
        assertTrue(autorizacion.autorizarVendedor(1, idEmpleado));

        int stockAntes = productoRepository.findById(1).orElseThrow().getStock();
        VentaDTO venta = ventas.registrarVenta(1, 1, List.of(new ItemDTO(1, 5, 0.0, 0.0)));
        int stockDespues = productoRepository.findById(1).orElseThrow().getStock();

        assertEquals("REGISTRADA", venta.estado());
        assertEquals(1, venta.idVendedor());
        assertEquals(1, venta.idCliente());
        assertEquals(1, venta.items().size());
        assertEquals(22500.0, venta.total());
        assertEquals(stockAntes - 5, stockDespues);
        assertEquals(1, ventaRepository.count());
    }

    @Test
    void rechazoPorVendedorNoAutorizadoNoRegistraNiTocaStock() {
        int stockAntes = productoRepository.findById(1).orElseThrow().getStock();

        assertThrows(
                VendedorNoAutorizadoException.class,
                () -> ventas.registrarVenta(2, 1, List.of(new ItemDTO(1, 2, 0.0, 0.0)))
        );

        int stockDespues = productoRepository.findById(1).orElseThrow().getStock();
        assertEquals(stockAntes, stockDespues);
        assertEquals(0, ventaRepository.count());
    }

    @Test
    void rechazoPorStockInsuficienteNoRegistraNiTocaStock() {
        assertTrue(autorizacion.autorizarVendedor(1, idEmpleado));

        int stockAntes = productoRepository.findById(2).orElseThrow().getStock();

        assertThrows(
                StockInsuficienteException.class,
                () -> ventas.registrarVenta(1, 1, List.of(new ItemDTO(2, 999, 0.0, 0.0)))
        );

        int stockDespues = productoRepository.findById(2).orElseThrow().getStock();
        assertEquals(stockAntes, stockDespues);
        assertEquals(0, ventaRepository.count());
    }
}

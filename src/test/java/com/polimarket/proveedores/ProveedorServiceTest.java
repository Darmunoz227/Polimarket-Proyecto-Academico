package com.polimarket.proveedores;

import com.polimarket.bodega.api.IBodega;
import com.polimarket.bodega.domain.Producto;
import com.polimarket.bodega.repository.MovimientoInventarioRepository;
import com.polimarket.bodega.repository.ProductoRepository;
import com.polimarket.common.dto.ItemDTO;
import com.polimarket.proveedores.api.IProveedor;
import com.polimarket.proveedores.repository.OrdenCompraRepository;
import com.polimarket.proveedores.repository.ProveedorRepository;
import com.polimarket.rrhh.repository.AutorizacionRepository;
import com.polimarket.rrhh.repository.EmpleadoRRHHRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class ProveedorServiceTest {

    @Autowired
    private IProveedor proveedor;

    @Autowired
    private IBodega bodega;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private MovimientoInventarioRepository movimientoInventarioRepository;

    @Autowired
    private OrdenCompraRepository ordenCompraRepository;

    @Autowired
    private ProveedorRepository proveedorRepository;

    @Autowired
    private AutorizacionRepository autorizacionRepository;

    @Autowired
    private EmpleadoRRHHRepository empleadoRRHHRepository;

    @BeforeEach
    void setUp() {
        ordenCompraRepository.deleteAll();
        movimientoInventarioRepository.deleteAll();
        productoRepository.deleteAll();
        productoRepository.save(new Producto("Cafe", 15000.0, 40, 10));
    }

    @Test
    void registrarAbastecimientoSumaStockYCreaMovimientoEntrada() {
        int idProducto = productoRepository.findAll().get(0).getIdProducto();
        int stockAntes = productoRepository.findById(idProducto).orElseThrow().getStock();

        assertTrue(proveedor.registrarAbastecimiento(1, List.of(new ItemDTO(idProducto, 10, 15000.0, 0.0))) != null);

        int stockDespues = productoRepository.findById(idProducto).orElseThrow().getStock();
        assertEquals(stockAntes + 10, stockDespues);
        assertEquals(1, movimientoInventarioRepository.count());
        assertEquals(1, ordenCompraRepository.count());
    }
}

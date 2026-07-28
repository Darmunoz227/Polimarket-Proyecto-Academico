package com.polimarket.bodega;

import com.polimarket.bodega.api.IBodega;
import com.polimarket.bodega.domain.MovimientoInventario;
import com.polimarket.bodega.domain.Producto;
import com.polimarket.bodega.domain.TipoMov;
import com.polimarket.bodega.repository.MovimientoInventarioRepository;
import com.polimarket.bodega.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class BodegaServiceTest {

    @Autowired
    private IBodega bodega;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private MovimientoInventarioRepository movimientoInventarioRepository;

    private int idProducto;

    @BeforeEach
    void setUp() {
        movimientoInventarioRepository.deleteAll();
        productoRepository.deleteAll();

        Producto producto = new Producto("Producto Prueba", 1000.0, 10, 2);
        idProducto = productoRepository.save(producto).getIdProducto();
    }

    @Test
    void registrarSalidaConStockSuficienteDescuentaYCreaMovimiento() {
        boolean resultado = bodega.registrarSalida(idProducto, 4);

        assertTrue(resultado);
        Producto actualizado = productoRepository.findById(idProducto).orElseThrow();
        assertEquals(6, actualizado.getStock());

        List<MovimientoInventario> movimientos = movimientoInventarioRepository.findAll();
        assertEquals(1, movimientos.size());
        assertEquals(TipoMov.SALIDA, movimientos.get(0).getTipo());
        assertEquals(4, movimientos.get(0).getCantidad());
        assertEquals(idProducto, movimientos.get(0).getIdProducto());
    }

    @Test
    void registrarSalidaConStockInsuficienteNoAlteraStock() {
        boolean resultado = bodega.registrarSalida(idProducto, 50);

        assertFalse(resultado);
        Producto actualizado = productoRepository.findById(idProducto).orElseThrow();
        assertEquals(10, actualizado.getStock());
        assertEquals(0, movimientoInventarioRepository.count());
    }

    @Test
    void registrarEntradaSumaStockYCreaMovimiento() {
        boolean resultado = bodega.registrarEntrada(idProducto, 3);

        assertTrue(resultado);
        Producto actualizado = productoRepository.findById(idProducto).orElseThrow();
        assertEquals(13, actualizado.getStock());

        List<MovimientoInventario> movimientos = movimientoInventarioRepository.findAll();
        assertEquals(1, movimientos.size());
        assertEquals(TipoMov.ENTRADA, movimientos.get(0).getTipo());
        assertEquals(3, movimientos.get(0).getCantidad());
        assertEquals(idProducto, movimientos.get(0).getIdProducto());
    }
}

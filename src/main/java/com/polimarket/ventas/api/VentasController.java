package com.polimarket.ventas.api;

import com.polimarket.common.dto.ClienteDTO;
import com.polimarket.common.dto.ItemDTO;
import com.polimarket.common.dto.ProductoDTO;
import com.polimarket.common.dto.VentaDTO;
import com.polimarket.ventas.api.dto.VentaItemRequest;
import com.polimarket.ventas.api.dto.VentaRequest;
import com.polimarket.ventas.service.StockInsuficienteException;
import com.polimarket.ventas.service.VendedorNoAutorizadoException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@CrossOrigin
@RestController
@RequestMapping("/api/ventas")
public class VentasController {

    private final IVentas ventas;

    public VentasController(IVentas ventas) {
        this.ventas = ventas;
    }

    @GetMapping("/productos")
    public List<ProductoDTO> consultarProductos() {
        return ventas.consultarProductos();
    }

    @GetMapping("/clientes")
    public List<ClienteDTO> consultarClientes() {
        return ventas.consultarClientes();
    }

    @PostMapping("/")
    public VentaDTO registrarVenta(@Valid @RequestBody VentaRequest request) {
        List<ItemDTO> items = request.items().stream()
                .map(this::mapItem)
                .toList();

        return ventas.registrarVenta(request.idVendedor(), request.idCliente(), items);
    }

    @ExceptionHandler(VendedorNoAutorizadoException.class)
    public ResponseEntity<Map<String, String>> manejarVendedorNoAutorizado(VendedorNoAutorizadoException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("message", ex.getMessage()));
    }

    @ExceptionHandler(StockInsuficienteException.class)
    public ResponseEntity<Map<String, String>> manejarStockInsuficiente(StockInsuficienteException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("message", ex.getMessage()));
    }

    private ItemDTO mapItem(VentaItemRequest item) {
        return new ItemDTO(item.idProducto(), item.cantidad(), 0.0, 0.0);
    }
}

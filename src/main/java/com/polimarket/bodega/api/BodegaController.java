package com.polimarket.bodega.api;

import com.polimarket.bodega.api.dto.SalidaRequest;
import com.polimarket.common.dto.ProductoDTO;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin
@Validated
@RestController
@RequestMapping("/api/bodega")
public class BodegaController {

    private final IBodega bodega;

    public BodegaController(IBodega bodega) {
        this.bodega = bodega;
    }

    @GetMapping("/disponibilidad/{idProducto}")
    public boolean verificarDisponibilidad(
            @PathVariable int idProducto,
            @RequestParam int cantidad
    ) {
        return bodega.verificarDisponibilidad(idProducto, cantidad);
    }

    @GetMapping("/stock/{idProducto}")
    public int consultarStock(@PathVariable int idProducto) {
        return bodega.consultarStock(idProducto);
    }

    @GetMapping("/productos")
    public List<ProductoDTO> consultarProductos() {
        return bodega.consultarProductos();
    }

    @PostMapping("/salida")
    public boolean registrarSalida(@Valid @RequestBody SalidaRequest request) {
        return bodega.registrarSalida(request.idProducto(), request.cantidad());
    }
}

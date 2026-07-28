package com.polimarket.entregas.api;

import com.polimarket.common.dto.EntregaDTO;
import com.polimarket.entregas.api.dto.EntregaRequest;
import com.polimarket.entregas.api.dto.ProgramarEntregaRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.Map;

@CrossOrigin
@RestController
@RequestMapping("/api/entregas")
public class EntregaController {

    private final IEntrega entrega;

    public EntregaController(IEntrega entrega) {
        this.entrega = entrega;
    }

    @PostMapping("/")
    public EntregaDTO registrarEntrega(@Valid @RequestBody EntregaRequest request) {
        return entrega.registrarEntrega(request.idVenta(), request.direccion());
    }

    @PutMapping("/{id}/programar")
    public Map<String, Boolean> programarEntrega(@PathVariable int id, @Valid @RequestBody ProgramarEntregaRequest request) {
        return Map.of("success", entrega.programarEntrega(id, request.fecha()));
    }
}

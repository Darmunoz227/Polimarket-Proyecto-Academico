package com.polimarket.rrhh.api;

import com.polimarket.rrhh.api.dto.AutorizarRequest;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin
@Validated
@RestController
@RequestMapping("/api/autorizacion")
public class AutorizacionController {

    private final IAutorizacion autorizacion;

    public AutorizacionController(IAutorizacion autorizacion) {
        this.autorizacion = autorizacion;
    }

    @PostMapping("/autorizar")
    public boolean autorizarVendedor(@Valid @RequestBody AutorizarRequest request) {
        return autorizacion.autorizarVendedor(request.idVendedor(), request.idEmpleado());
    }

    @GetMapping("/estado/{idVendedor}")
    public boolean estaAutorizado(@PathVariable int idVendedor) {
        return autorizacion.estaAutorizado(idVendedor);
    }
}

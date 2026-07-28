package com.polimarket.proveedores.api;

import com.polimarket.common.dto.ItemDTO;
import com.polimarket.common.dto.OrdenCompraDTO;
import com.polimarket.common.dto.ProveedorDTO;
import com.polimarket.proveedores.api.dto.AbastecimientoRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/proveedor")
public class ProveedorController {

    private final IProveedor proveedor;

    public ProveedorController(IProveedor proveedor) {
        this.proveedor = proveedor;
    }

    @PostMapping("/abastecimiento")
    public OrdenCompraDTO registrarAbastecimiento(@Valid @RequestBody AbastecimientoRequest request) {
        List<ItemDTO> items = request.items();
        return proveedor.registrarAbastecimiento(request.idProveedor(), items);
    }

    @GetMapping("/{idProducto}")
    public List<ProveedorDTO> consultarProveedores(@PathVariable int idProducto) {
        return proveedor.consultarProveedores(idProducto);
    }
}

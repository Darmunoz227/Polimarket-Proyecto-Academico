package com.polimarket.proveedores.repository;

import com.polimarket.proveedores.domain.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProveedorRepository extends JpaRepository<Proveedor, Integer> {
}

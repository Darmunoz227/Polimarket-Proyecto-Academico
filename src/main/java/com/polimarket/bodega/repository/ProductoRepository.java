package com.polimarket.bodega.repository;

import com.polimarket.bodega.domain.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}

package com.polimarket.ventas.repository;

import com.polimarket.ventas.domain.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaRepository extends JpaRepository<Venta, Integer> {
}

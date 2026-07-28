package com.polimarket.entregas.repository;

import com.polimarket.entregas.domain.Entrega;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntregaRepository extends JpaRepository<Entrega, Integer> {
}

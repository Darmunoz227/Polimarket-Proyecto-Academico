package com.polimarket.rrhh.repository;

import com.polimarket.rrhh.domain.Autorizacion;
import com.polimarket.rrhh.domain.EstadoAut;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AutorizacionRepository extends JpaRepository<Autorizacion, Integer> {

    Optional<Autorizacion> findByIdVendedorAndEstado(int idVendedor, EstadoAut estado);
}

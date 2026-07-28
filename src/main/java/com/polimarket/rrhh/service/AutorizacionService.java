package com.polimarket.rrhh.service;

import com.polimarket.rrhh.api.IAutorizacion;
import com.polimarket.rrhh.domain.Autorizacion;
import com.polimarket.rrhh.domain.EstadoAut;
import com.polimarket.rrhh.repository.AutorizacionRepository;
import com.polimarket.rrhh.repository.EmpleadoRRHHRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class AutorizacionService implements IAutorizacion {

    private final EmpleadoRRHHRepository empleadoRRHHRepository;
    private final AutorizacionRepository autorizacionRepository;

    public AutorizacionService(
            EmpleadoRRHHRepository empleadoRRHHRepository,
            AutorizacionRepository autorizacionRepository
    ) {
        this.empleadoRRHHRepository = empleadoRRHHRepository;
        this.autorizacionRepository = autorizacionRepository;
    }

    @Override
    @Transactional
    public boolean autorizarVendedor(int idVendedor, int idEmpleado) {
        if (idVendedor <= 0 || idEmpleado <= 0) {
            return false;
        }

        if (!empleadoRRHHRepository.existsById(idEmpleado)) {
            return false;
        }

        LocalDate hoy = LocalDate.now();
        Autorizacion autorizacion = new Autorizacion(
                idVendedor,
                idEmpleado,
                hoy,
                EstadoAut.VIGENTE,
                hoy.plusYears(1)
        );
        autorizacionRepository.save(autorizacion);

        return true;
    }

    @Override
    public boolean estaAutorizado(int idVendedor) {
        LocalDate hoy = LocalDate.now();

        return autorizacionRepository
                .findByIdVendedorAndEstado(idVendedor, EstadoAut.VIGENTE)
                .map(aut -> !aut.getVigenciaHasta().isBefore(hoy))
                .orElse(false);
    }
}

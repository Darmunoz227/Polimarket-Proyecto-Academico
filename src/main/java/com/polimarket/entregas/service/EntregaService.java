package com.polimarket.entregas.service;

import com.polimarket.common.dto.EntregaDTO;
import com.polimarket.entregas.api.IEntrega;
import com.polimarket.entregas.domain.Entrega;
import com.polimarket.entregas.domain.EstadoEnt;
import com.polimarket.entregas.repository.EntregaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class EntregaService implements IEntrega {

    private final EntregaRepository entregaRepository;

    public EntregaService(EntregaRepository entregaRepository) {
        this.entregaRepository = entregaRepository;
    }

    @Override
    @Transactional
    public EntregaDTO registrarEntrega(int idVenta, String direccion) {
        Entrega entrega = new Entrega(idVenta, LocalDate.now(), direccion, EstadoEnt.PENDIENTE);
        Entrega guardada = entregaRepository.save(entrega);

        return new EntregaDTO(
                guardada.getIdEntrega(),
                guardada.getIdVenta(),
                guardada.getFecha(),
                guardada.getDireccion(),
                guardada.getEstado().name()
        );
    }

    @Override
    @Transactional
    public boolean programarEntrega(int idEntrega, LocalDate fecha) {
        Entrega entrega = entregaRepository.findById(idEntrega).orElse(null);
        if (entrega == null) {
            return false;
        }

        entrega.setEstado(EstadoEnt.PROGRAMADA);
        entrega.setFecha(fecha);
        entregaRepository.save(entrega);
        return true;
    }
}

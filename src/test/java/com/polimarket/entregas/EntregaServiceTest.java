package com.polimarket.entregas;

import com.polimarket.common.dto.EntregaDTO;
import com.polimarket.entregas.api.IEntrega;
import com.polimarket.entregas.domain.Entrega;
import com.polimarket.entregas.domain.EstadoEnt;
import com.polimarket.entregas.repository.EntregaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class EntregaServiceTest {

    @Autowired
    private IEntrega entrega;

    @Autowired
    private EntregaRepository entregaRepository;

    @Test
    void registrarEntregaCreaPendiente() {
        EntregaDTO dto = entrega.registrarEntrega(1, "Calle 1 #2-3");

        assertEquals("PENDIENTE", dto.estado());
        assertEquals(1, dto.idVenta());
        assertEquals("Calle 1 #2-3", dto.direccion());
        assertEquals(1, entregaRepository.count());
    }

    @Test
    void programarEntregaCambiaAProgramada() {
        EntregaDTO dto = entrega.registrarEntrega(1, "Calle 1 #2-3");
        boolean resultado = entrega.programarEntrega(dto.idEntrega(), LocalDate.of(2026, 8, 1));

        assertTrue(resultado);
        Entrega actualizada = entregaRepository.findById(dto.idEntrega()).orElseThrow();
        assertEquals(EstadoEnt.PROGRAMADA, actualizada.getEstado());
        assertEquals(LocalDate.of(2026, 8, 1), actualizada.getFecha());
    }
}

package com.polimarket.rrhh;

import com.polimarket.rrhh.api.IAutorizacion;
import com.polimarket.rrhh.domain.Autorizacion;
import com.polimarket.rrhh.domain.EmpleadoRRHH;
import com.polimarket.rrhh.domain.EstadoAut;
import com.polimarket.rrhh.repository.AutorizacionRepository;
import com.polimarket.rrhh.repository.EmpleadoRRHHRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class AutorizacionServiceTest {

    @Autowired
    private IAutorizacion autorizacion;

    @Autowired
    private EmpleadoRRHHRepository empleadoRRHHRepository;

    @Autowired
    private AutorizacionRepository autorizacionRepository;

    private int idEmpleado;

    @BeforeEach
    void setUp() {
        autorizacionRepository.deleteAll();
        empleadoRRHHRepository.deleteAll();

        EmpleadoRRHH empleado = empleadoRRHHRepository.save(new EmpleadoRRHH("Ana Torres", "Gestor RRHH"));
        idEmpleado = empleado.getIdEmpleado();
    }

    @Test
    void autorizarVendedorCreaAutorizacionVigenteYEstadoTrue() {
        boolean creado = autorizacion.autorizarVendedor(1, idEmpleado);
        boolean autorizado = autorizacion.estaAutorizado(1);

        assertTrue(creado);
        assertTrue(autorizado);

        Optional<Autorizacion> aut = autorizacionRepository.findByIdVendedorAndEstado(1, EstadoAut.VIGENTE);
        assertTrue(aut.isPresent());
        assertEquals(LocalDate.now().plusYears(1), aut.get().getVigenciaHasta());
    }

    @Test
    void vendedorSinAutorizacionRetornaFalse() {
        boolean autorizado = autorizacion.estaAutorizado(2);
        assertFalse(autorizado);
    }
}

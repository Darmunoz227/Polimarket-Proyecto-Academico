package com.polimarket.rrhh.service;

import com.polimarket.rrhh.domain.EmpleadoRRHH;
import com.polimarket.rrhh.repository.AutorizacionRepository;
import com.polimarket.rrhh.repository.EmpleadoRRHHRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RrhhDataSeeder {

    @Bean
    CommandLineRunner seedRrhh(
            EmpleadoRRHHRepository empleadoRRHHRepository,
            AutorizacionRepository autorizacionRepository
    ) {
        return args -> {
            if (empleadoRRHHRepository.count() == 0) {
                empleadoRRHHRepository.save(new EmpleadoRRHH("Ana Torres", "Gestor RRHH"));
            }

            // Vendedores de referencia para pruebas de flujo: 1 y 2.
            // No se insertan autorizaciones iniciales para que ambos arranquen sin autorizar.
            if (autorizacionRepository.count() == 0) {
                // Intencionalmente vacio.
            }
        };
    }
}

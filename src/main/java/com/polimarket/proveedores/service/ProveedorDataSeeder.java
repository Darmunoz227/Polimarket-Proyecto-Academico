package com.polimarket.proveedores.service;

import com.polimarket.proveedores.domain.Proveedor;
import com.polimarket.proveedores.repository.ProveedorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ProveedorDataSeeder {

    @Bean
    CommandLineRunner seedProveedores(ProveedorRepository proveedorRepository) {
        return args -> {
            if (proveedorRepository.count() == 0) {
                proveedorRepository.saveAll(List.of(
                        new Proveedor(1, "Distribuidora Andina", "andina@example.com"),
                        new Proveedor(2, "Mayorista La 14", "la14@example.com")
                ));
            }
        };
    }
}

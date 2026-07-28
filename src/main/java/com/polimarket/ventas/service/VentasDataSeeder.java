package com.polimarket.ventas.service;

import com.polimarket.ventas.domain.Cliente;
import com.polimarket.ventas.domain.Vendedor;
import com.polimarket.ventas.repository.ClienteRepository;
import com.polimarket.ventas.repository.VendedorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class VentasDataSeeder {

    @Bean
    CommandLineRunner seedVentas(VendedorRepository vendedorRepository, ClienteRepository clienteRepository) {
        return args -> {
            if (!vendedorRepository.existsById(1)) {
                vendedorRepository.save(new Vendedor(1, "Carlos Ruiz", "10000001", false));
            }
            if (!vendedorRepository.existsById(2)) {
                vendedorRepository.save(new Vendedor(2, "Luisa Perez", "10000002", false));
            }

            if (clienteRepository.count() == 0) {
                clienteRepository.saveAll(List.of(
                        new Cliente(1, "Tienda Dona Rosa", "Calle 10 #12-34", "3001112233"),
                        new Cliente(2, "Minimercado El Sol", "Carrera 8 #45-20", "3004445566")
                ));
            }
        };
    }
}

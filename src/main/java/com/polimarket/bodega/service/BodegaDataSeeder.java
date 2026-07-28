package com.polimarket.bodega.service;

import com.polimarket.bodega.domain.Producto;
import com.polimarket.bodega.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class BodegaDataSeeder {

    @Bean
    CommandLineRunner seedProductos(ProductoRepository productoRepository) {
        return args -> {
            if (productoRepository.count() > 0) {
                return;
            }

            List<Producto> productos = List.of(
                    new Producto("Arroz", 4500.0, 100, 20),
                    new Producto("Aceite", 12000.0, 60, 15),
                    new Producto("Azucar", 3800.0, 80, 20),
                    new Producto("Cafe", 15000.0, 40, 10),
                    new Producto("Sal", 2200.0, 120, 25)
            );

            productoRepository.saveAll(productos);
        };
    }
}

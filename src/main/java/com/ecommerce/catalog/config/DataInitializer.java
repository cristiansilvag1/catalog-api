package com.ecommerce.catalog.config;

import com.ecommerce.catalog.entity.Product;
import com.ecommerce.catalog.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@SuppressWarnings("null")
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(ProductRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.saveAll(List.of(
                    new Product("Laptop Pro 15", "Laptop 16GB RAM SSD 512GB", 1299.99, 25, "Computadores"),
                    new Product("Mouse Ergonomico", "Mouse inalambrico ergonomico", 45.50, 100, "Perifericos"),
                    new Product("Teclado Mecanico RGB", "Switches azules retroiluminado", 89.99, 60, "Perifericos"),
                    new Product("Monitor 4K 27 pulgadas", "Panel IPS UHD 144Hz", 549.00, 15, "Monitores"),
                    new Product("Auriculares BT", "Cancelacion activa de ruido", 199.99, 40, "Audio")
                ));
                System.out.println(">>> Datos de prueba cargados en H2.");
            }
        };
    }
}

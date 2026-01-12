package org.example.inventoryservice;

import org.example.inventoryservice.entities.Product;
import org.example.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.UUID;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(ProductRepository productRepository){
        return args -> {
            // Clear existing data (optional - remove if you want to keep existing data)
            productRepository.deleteAll();
            
            // Add your products here - modify name, price, and quantity as needed
            productRepository.save(Product.builder()
                    .id(UUID.randomUUID().toString())
                    .name("Laptop")
                    .price(4500)
                    .quantity(15)
                    .build());

            productRepository.save(Product.builder()
                    .id(UUID.randomUUID().toString())
                    .name("Desktop Computer")
                    .price(3000)
                    .quantity(20)
                    .build());

            productRepository.save(Product.builder()
                    .id(UUID.randomUUID().toString())
                    .name("Printer")
                    .price(1200)
                    .quantity(30)
                    .build());

            productRepository.save(Product.builder()
                    .id(UUID.randomUUID().toString())
                    .name("Smartphone")
                    .price(8000)
                    .quantity(25)
                    .build());
            
            productRepository.save(Product.builder()
                    .id(UUID.randomUUID().toString())
                    .name("Tablet")
                    .price(2500)
                    .quantity(18)
                    .build());
            
            productRepository.save(Product.builder()
                    .id(UUID.randomUUID().toString())
                    .name("Monitor")
                    .price(1500)
                    .quantity(35)
                    .build());

            // Print all products to console
            productRepository.findAll().forEach(p -> {
                System.out.println("=========================================");
                System.out.println("ID: " + p.getId());
                System.out.println("Name: " + p.getName());
                System.out.println("Price: " + p.getPrice());
                System.out.println("Quantity: " + p.getQuantity());
                System.out.println("=========================================");
            });
        };
    }
}

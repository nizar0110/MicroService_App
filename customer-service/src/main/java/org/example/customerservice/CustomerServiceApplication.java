package org.example.customerservice;

import org.example.customerservice.config.CustomerConfigParams;
import org.example.customerservice.entities.Customer;
import org.example.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableConfigurationProperties(CustomerConfigParams.class)
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerRepository customerRepository){
        return args -> {
            // Clear existing data (optional - remove if you want to keep existing data)
            customerRepository.deleteAll();
            
            // Add your customers here - modify names and emails as needed
            customerRepository.save(Customer.builder()
                    .name("Aej Zakaria").email("aej.zakaria@example.com").build());

            customerRepository.save(Customer.builder()
                    .name("Talbany Nizar").email("talbany.nizar@example.com").build());

            customerRepository.save(Customer.builder()
                    .name("El adlani Mouad").email("adlani.mouad@example.com").build());
            
            customerRepository.save(Customer.builder()
                    .name(" bajdid aboubakr").email("bjd.aboubakr@example.com").build());
            
            customerRepository.save(Customer.builder()
                    .name("serraf youssef").email("srr.youssef@example.com").build());

            // Print all customers to console
            customerRepository.findAll().forEach(c ->{
                System.out.println("=========================================");
                System.out.println("ID: " + c.getId());
                System.out.println("Name: " + c.getName());
                System.out.println("Email: " + c.getEmail());
                System.out.println("=========================================");
            });
        };
    }

}

package com.example.spring_enset;

import com.example.spring_enset.entities.Product;
import com.example.spring_enset.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringEnsetApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringEnsetApplication.class, args);
    }

    @Bean
    CommandLineRunner start(ProductRepository productRepository) {
        return args -> {
            productRepository.save(Product.builder().name("computer").price(1200).quantite(10).build());
            productRepository.save(Product.builder().name("printer").price(300).quantite(5).build());
            productRepository.save(Product.builder().name("smartphone").price(800).quantite(12).build());

            productRepository.findAll().forEach(p -> {
                System.out.println(p.toString());
            });
        };
    }
}
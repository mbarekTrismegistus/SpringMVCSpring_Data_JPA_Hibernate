package com.example.spring_enset.repositories;

import com.example.spring_enset.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
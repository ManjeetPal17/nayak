package com.example.nykaa.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.nykaa.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(String category);
    List<Product> findByNameContainingIgnoreCaseOrBrandContainingIgnoreCase(String name, String brand);
}

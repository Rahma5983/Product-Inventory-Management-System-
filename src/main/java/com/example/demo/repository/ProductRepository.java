package com.example.demo.repository;

import com.example.demo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Spring Data JPA automatically generates these queries from the method names
    List<Product> findByQuantityLessThan(Integer threshold);
    List<Product> findByCategoryIgnoreCase(String category);
}
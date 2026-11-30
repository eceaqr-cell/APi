package com.chhannon.m1spring.repository;

import com.chhannon.m1spring.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}

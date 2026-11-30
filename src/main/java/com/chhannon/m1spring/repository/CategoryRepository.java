package com.chhannon.m1spring.repository;

import com.chhannon.m1spring.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}

package com.chhannon.m1spring.repository;

import com.chhannon.m1spring.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}

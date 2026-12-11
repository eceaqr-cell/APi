package com.chhannon.m1spring.repository;

import com.chhannon.m1spring.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
// Derived Query Method -DQM
    //SELECT EXISTS (SELECT 1 FROM users WHERE username =?
    boolean existsByUsername(String username);
    Optional<User> findByUsername(String username);

}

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
    boolean existsByUsernameAndIsActive(String username, Boolean isActive);
    Optional<User> findByUsernameAndIsActiveTrue(String username);

    // Prefix
    List<User> findByFullNameStartsWithIgnoreCase(String fullName);
    List<User> findByFullNameContainsIgnoreCase(String fullName);

}

package com.chhannon.m1spring.repository;

import com.chhannon.m1spring.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

//    boolean checkById(UUID id);
//
//    void deleteOne(UUID id);
//
//    void insertOne(User user);
//
//    Collection<Object> selectAll();
}

package com.chhannon.m1spring.repository;

import com.chhannon.m1spring.dto.UserResponse;
import com.chhannon.m1spring.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class UserRepositoryTest {
    @Autowired
    private UserRepository userRepository;
        @Test
                void testFinByFullNameStartsWith(){
            String search ="c";
            List<User>users = userRepository.findByFullNameStartsWithIgnoreCase(search);
            users.forEach( user -> {
                IO.println("Fond user: " + user.getFullName());
                IO.println("................");
            });

        }
    @Test
    void testFinByFullNameContains(){
        String search ="r";
        List<User> users = userRepository.findByFullNameStartsContainsIgnoreCase(search);
        users.forEach( user -> {
            IO.println("Fond user: " + user.getFullName());
            IO.println("................");
        });

    }

}

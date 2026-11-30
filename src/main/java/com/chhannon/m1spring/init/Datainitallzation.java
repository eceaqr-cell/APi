package com.chhannon.m1spring.init;

import com.chhannon.m1spring.model.User;
import com.chhannon.m1spring.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor

public class Datainitallzation {
    private final UserRepository userRepository;
    @PostConstruct
    void init(){
        if (userRepository.count()== 0){
            User user = new User();
            user.setFullName("Home");
            user.setUsername("About");
            user.setPassword("chhannon123");
            user.setIsActive(true);

            User user2 = new User();
            user2.setFullName("Edit");
            user2.setUsername("edit");
            user2.setPassword("chhannon123");
            user2.setIsActive(true);

            User user3 = new User();
            user3.setFullName("chhannon");
            user3.setUsername("opp");
            user3.setPassword("chhannon123");
            user3.setIsActive(false);

            userRepository.save(user);
            userRepository.save(user2);
            userRepository.save(user3);


        }
    }
}


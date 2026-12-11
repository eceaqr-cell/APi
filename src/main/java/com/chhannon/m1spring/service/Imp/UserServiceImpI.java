package com.chhannon.m1spring.service.Imp;

import com.chhannon.m1spring.dto.UserCreateRequest;
import com.chhannon.m1spring.dto.UserResponse;
import com.chhannon.m1spring.dto.UserUpdateRequest;
import com.chhannon.m1spring.mapper.UserMapper;
import com.chhannon.m1spring.model.User;
import com.chhannon.m1spring.repository.UserRepository;
import com.chhannon.m1spring.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpI implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponse create(UserCreateRequest userCreateRequest) {
        // Validate username
//        if(userRepository.existsByUsernameAndIsActive(userCreateRequest.username)){
//            throw new ResponseStatusException(HttpStatus.CREATED,"Username already exists");
//        }
        userRepository.findByUsernameAndIsActiveTrue(userCreateRequest.username())
                .ifPresent((user)->{
                    throw new ResponseStatusException(HttpStatus.CREATED, "User already exists");
                });
        User user = userMapper.mapUserCreateRequestToUser(userCreateRequest);
        user.setIsActive(true);

        User savedUser = userRepository.save(user);
        log.info("After saving user: {}", savedUser.getId());

        return userMapper.mapUserToUserResponse(savedUser);
    }

    private String userCreateRequest() {


        return "";
    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }

    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::mapUserToUserResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Resource not found"));
    }

    @Override
    public void deleteById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));
        userRepository.delete(user);
//        log.info("After delete user: {}", id);
    }


    @Override

    public UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest) {


        User user = null;
        userMapper.mapUserUpdateRequestToUser(userUpdateRequest, user);
        userRepository.save(user);

        return userMapper.mapUserToUserResponse(user);
    }
}
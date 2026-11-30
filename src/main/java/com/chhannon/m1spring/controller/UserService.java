package com.chhannon.m1spring.controller;

import com.chhannon.m1spring.dto.UserCreateRequest;
import com.chhannon.m1spring.dto.UserResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
class UserService {

    public void deleteById(UUID id) {
    }

    public UserResponse create(UserCreateRequest userCreateRequest) {
        return null;
    }

    public List<UserResponse> getAll() {
        return List.of();
    }
}

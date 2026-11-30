package com.chhannon.m1spring.service;

import com.chhannon.m1spring.dto.UserCreateRequest;
import com.chhannon.m1spring.dto.UserResponse;
import com.chhannon.m1spring.dto.UserUpdateRequest;

import java.util.List;
import java.util.UUID;

public interface UserService {
    UserResponse create(UserCreateRequest userCreateRequest);
    List<UserResponse> getAll();
    UserResponse getById(UUID id);
    void deleteById(UUID id);
    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);
}
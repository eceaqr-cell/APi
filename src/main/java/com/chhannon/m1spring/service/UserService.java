package com.chhannon.m1spring.service;

import com.chhannon.m1spring.dto.UserCreateRequest;
import com.chhannon.m1spring.dto.UserResponse;
import com.chhannon.m1spring.dto.UserUpdateRequest;
import com.chhannon.m1spring.model.User;

import java.util.List;
import java.util.UUID;

public interface UserService {
    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);

    // Delete user by ID
    // Return type
    // Parameter type
    void deleteById(UUID id);


    UserResponse create(UserCreateRequest userCreateRequest);

    List<UserResponse> getAll();

    User getById(UUID id);

    UserResponse updateById(UserUpdateRequest userUpdateRequest);
}

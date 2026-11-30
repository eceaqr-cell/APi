package com.chhannon.m1spring.dto;

public record UserCreateRequest(
        String username,
        String password,
        String fullName
) {
}

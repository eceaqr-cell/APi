package com.chhannon.m1spring.dto;

public record UserUpdateRequest(
        String fullname,
        Boolean isActive
) {
}

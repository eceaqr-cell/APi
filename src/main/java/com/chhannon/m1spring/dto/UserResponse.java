package com.chhannon.m1spring.dto;

import jdk.jshell.Snippet;
import lombok.Builder;

import java.util.UUID;
@Builder
public record UserResponse(
        UUID id,
        String fullName,
        Boolean isActive
) {
}

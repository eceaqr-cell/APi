package com.chhannon.m1spring.dto;

import com.chhannon.m1spring.model.User;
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

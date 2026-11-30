package com.chhannon.m1spring.dto;

import lombok.Builder;

public record CategoryResponse() {
    @Builder
    public record categoryresponse(Integer id, String name, String icon) {
    }
}

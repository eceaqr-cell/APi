package com.chhannon.m1spring.dto;

public record CategoryCreateRequest() {
    public record categorycreaterequest(String name,
                                        String icon) {
    }
}

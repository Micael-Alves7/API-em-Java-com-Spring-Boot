package com.micael.demo.dto;

public record CreateUserDTO(
        String username,
        String email,
        String password
) {}
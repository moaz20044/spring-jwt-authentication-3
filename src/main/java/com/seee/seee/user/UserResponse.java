package com.seee.seee.user;

public record UserResponse(
    Long id,
    String name,
    String email,
    String role
) {}

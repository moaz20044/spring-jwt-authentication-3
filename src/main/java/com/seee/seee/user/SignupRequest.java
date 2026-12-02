package com.seee.seee.user;

public record SignupRequest(
    String name,
    String email,
    String password
) {}

package com.example.bestonlinestore.users.dtos;

public record UserUpdateRequest(
        String email,
        String username,
        String password
){}

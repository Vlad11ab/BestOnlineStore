package com.example.bestonlinestore.users.dtos;

public record UserPatchRequest(
        String email,
        String username,
        String password
){}

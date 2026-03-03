package com.example.bestonlinestore.users.dtos;

import jakarta.validation.constraints.NotBlank;

public record UserPutRequest(
        @NotBlank
        String fullName,
        @NotBlank
        String email,
        @NotBlank
        String username,
        @NotBlank
        String password
){}

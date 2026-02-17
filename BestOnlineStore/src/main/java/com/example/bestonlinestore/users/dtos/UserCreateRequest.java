package com.example.bestonlinestore.users.dtos;

import jakarta.validation.constraints.NotBlank;

public record UserCreateRequest(

        @NotBlank
        String fullName,

        @NotBlank
        String email,

        @NotBlank
        String username,

        @NotBlank
        String password


){}

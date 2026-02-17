package com.example.bestonlinestore.users.dtos;


public record UserResponse(
        Long id,
        String fullName,
        String email,
        String username,
        String password

){}

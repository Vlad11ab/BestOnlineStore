package com.example.bestonlinestore.users.service.query;

import com.example.bestonlinestore.users.dtos.UserResponse;

import java.util.List;

public interface UserQueryService {

    List<UserResponse> getAllUsers();
    UserResponse getUserById(Long userId);
}

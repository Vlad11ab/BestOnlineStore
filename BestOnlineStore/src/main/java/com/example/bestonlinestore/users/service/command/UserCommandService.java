package com.example.bestonlinestore.users.service.command;

import com.example.bestonlinestore.users.dtos.UserCreateRequest;
import com.example.bestonlinestore.users.dtos.UserResponse;
import com.example.bestonlinestore.users.dtos.UserUpdateRequest;

public interface UserCommandService {

    UserResponse createUser(UserCreateRequest req);
    UserResponse updateUser(Long userId, UserUpdateRequest req);
    UserResponse deleteUser(Long userId);

}

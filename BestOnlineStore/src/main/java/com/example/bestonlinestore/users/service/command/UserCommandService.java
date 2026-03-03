package com.example.bestonlinestore.users.service.command;

import com.example.bestonlinestore.users.dtos.UserCreateRequest;
import com.example.bestonlinestore.users.dtos.UserPatchRequest;
import com.example.bestonlinestore.users.dtos.UserPutRequest;
import com.example.bestonlinestore.users.dtos.UserResponse;

public interface UserCommandService {

    UserResponse create(UserCreateRequest req);
    UserResponse patch(Long userId, UserPatchRequest req);
    UserResponse update(Long userId, UserPutRequest req);
    UserResponse delete(Long userId);

}

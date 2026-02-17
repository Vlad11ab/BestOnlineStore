package com.example.bestonlinestore.users.mappers;

import com.example.bestonlinestore.users.dtos.UserCreateRequest;
import com.example.bestonlinestore.users.dtos.UserResponse;
import com.example.bestonlinestore.users.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserCreateRequest req){
        if(req == null) return null;

        return User.builder()
                .fullName(req.fullName())
                .email(req.email())
                .username(req.username())
                .password(req.password())
                .build();
    }


    public UserResponse toDto(User user){

        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getUsername(),
                user.getPassword()
        );
    }

}

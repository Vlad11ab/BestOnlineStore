package com.example.bestonlinestore.users.service.command.impl;

import com.example.bestonlinestore.users.dtos.UserCreateRequest;
import com.example.bestonlinestore.users.dtos.UserResponse;
import com.example.bestonlinestore.users.dtos.UserUpdateRequest;
import com.example.bestonlinestore.users.exceptions.UserNotFoundException;
import com.example.bestonlinestore.users.mappers.UserMapper;
import com.example.bestonlinestore.users.model.User;
import com.example.bestonlinestore.users.repository.UserRepository;
import com.example.bestonlinestore.users.service.command.UserCommandService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class UserCommandServiceImpl implements UserCommandService {

    private UserRepository userRepository;
    private UserMapper userMapper;

    public UserCommandServiceImpl(UserRepository userRepository, UserMapper userMapper){
        this.userRepository = userRepository;
        this.userMapper = userMapper;

    }

    @Override
    @Transactional
    public UserResponse createUser(UserCreateRequest req) {
        User savedUser = userRepository.save(userMapper.toEntity(req));

        return userMapper.toDto(savedUser);
    }

    @Override
    @Transactional
    public UserResponse updateUser(Long userId, UserUpdateRequest req) {
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new UserNotFoundException(userId));

        user.setEmail("updatedEmail@update.com");
        user.setUsername("UpdatedUsername");
        user.setPassword("UpdatedPassword");

        return userMapper.toDto(user);
    }

    @Override
    @Transactional
    public UserResponse deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(()->new UserNotFoundException(userId));

        userRepository.delete(user);

        return userMapper.toDto(user);

    }
}

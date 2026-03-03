package com.example.bestonlinestore.users.service.command.impl;

import com.example.bestonlinestore.users.dtos.UserCreateRequest;
import com.example.bestonlinestore.users.dtos.UserPatchRequest;
import com.example.bestonlinestore.users.dtos.UserPutRequest;
import com.example.bestonlinestore.users.dtos.UserResponse;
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
    public UserResponse create(UserCreateRequest req) {
        User savedUser = userRepository.save(userMapper.toEntity(req));

        return userMapper.toDto(savedUser);
    }

    @Override
    @Transactional
    public UserResponse patch(Long userId, UserPatchRequest req) {
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new UserNotFoundException(userId));

        if(req.email()!=null && !req.email().isBlank()){
            user.setEmail(req.email());
        }
        if(req.username()!=null && !req.username().isBlank()){
            user.setUsername(req.username());
        }
        if(req.password()!=null && !req.password().isBlank()){
            user.setPassword(req.password());
        }


        return userMapper.toDto(user);
    }

    @Override
    @Transactional
    public UserResponse update(Long userId, UserPutRequest req) {
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new UserNotFoundException(userId));

        user.setFullName(req.fullName());
        user.setEmail(req.email());
        user.setUsername(req.username());
        user.setPassword(req.password());

        return userMapper.toDto(user);
    }

    @Override
    @Transactional
    public UserResponse delete(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(()->new UserNotFoundException(userId));

        userRepository.delete(user);

        return userMapper.toDto(user);

    }
}

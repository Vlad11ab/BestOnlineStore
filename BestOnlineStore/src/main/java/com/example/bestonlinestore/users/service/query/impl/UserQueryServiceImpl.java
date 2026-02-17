package com.example.bestonlinestore.users.service.query.impl;

import com.example.bestonlinestore.users.dtos.UserResponse;
import com.example.bestonlinestore.users.exceptions.UserNotFoundException;
import com.example.bestonlinestore.users.mappers.UserMapper;
import com.example.bestonlinestore.users.model.User;
import com.example.bestonlinestore.users.repository.UserRepository;
import com.example.bestonlinestore.users.service.query.UserQueryService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class UserQueryServiceImpl implements UserQueryService {

    private UserRepository userRepository;
    private UserMapper userMapper;

    public UserQueryServiceImpl(UserRepository userRepository, UserMapper userMapper){
        this.userRepository = userRepository;
        this.userMapper = userMapper;

//        this.getAllUsers();
//        this.getUserById(1L);
    }

    @Override
    @Transactional
    public List<UserResponse> getAllUsers() {
        System.out.println("Get All Users: ");
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public UserResponse getUserById(Long userId) {
        System.out.println("Get User By Id: ");
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new UserNotFoundException(userId));

        return userMapper.toDto(user);
    }
}

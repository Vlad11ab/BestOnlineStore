package com.example.bestonlinestore.users.controller;

import com.example.bestonlinestore.users.dtos.UserCreateRequest;
import com.example.bestonlinestore.users.dtos.UserPatchRequest;
import com.example.bestonlinestore.users.dtos.UserPutRequest;
import com.example.bestonlinestore.users.dtos.UserResponse;
import com.example.bestonlinestore.users.service.command.UserCommandService;
import com.example.bestonlinestore.users.service.query.UserQueryService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/online-store/users")
@Slf4j
public class UserController {

    private UserCommandService userCommandService;
    private UserQueryService userQueryService;

    public UserController(UserCommandService userCommandService, UserQueryService userQueryService){
        this.userCommandService = userCommandService;
        this.userQueryService = userQueryService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAll(){
        log.info("HTTP GET /api/v1/online-store/users/all");
        return ResponseEntity.status(HttpStatus.OK).body(userQueryService.getAllUsers());
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getById(@PathVariable Long userId){
        log.info("HTTP GET BY ID /api/v1/online-store/users/{}", userId);
        return ResponseEntity.status(HttpStatus.OK).body(userQueryService.getUserById(userId));
    }

    @PatchMapping("/{userId}")
    public ResponseEntity<UserResponse> patch (@PathVariable Long userId, @Valid @RequestBody UserPatchRequest patched){
        log.info("HTTP PATCH /api/v1/online-store/users/{}", userId);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(userCommandService.patch(userId, patched));
    }

    @PostMapping("/add")
    public ResponseEntity<UserResponse> add(@Valid @RequestBody UserCreateRequest user){
        log.info("HTTP POST /api/v1/users/add");
        return ResponseEntity.status(HttpStatus.CREATED).body(userCommandService.create(user));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserResponse> update (@PathVariable Long userId, @Valid @RequestBody UserPutRequest updated){
        log.info("HTTP PUT /api/v1/online-store/users/{}", userId);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(userCommandService.update(userId, updated));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> delete (@PathVariable Long userId){
        log.info("HTTP DELETE /api/v1/online-store/users{}", userId);
        userCommandService.delete(userId);
        return ResponseEntity.noContent().build();
    }



}

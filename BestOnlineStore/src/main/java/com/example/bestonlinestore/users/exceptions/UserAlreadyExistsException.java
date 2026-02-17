package com.example.bestonlinestore.users.exceptions;

public class UserAlreadyExistsException extends RuntimeException {
    public UserAlreadyExistsException(Long userId) {
        super("USER_ALREADY_EXISTS_EXCEPTION");
    }
}

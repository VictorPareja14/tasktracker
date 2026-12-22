package com.enterprise.tasktracker.exception;

public class UserAlreadyExistsException extends RuntimeException {
    public UserAlreadyExistsException(String username) {
        super("El usuario ya está registrado: " + username);
    }
}
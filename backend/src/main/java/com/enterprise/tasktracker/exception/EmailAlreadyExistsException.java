package com.enterprise.tasktracker.exception;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(@NotBlank(message = "El email es obligatorio") @Email(message = "El email debe ser válido") String email) {
        super("El email " + email + " ya existe");
    }

}

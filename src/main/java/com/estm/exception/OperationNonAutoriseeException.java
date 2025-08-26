package com.estm.exception;



import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception levée lorsqu'un utilisateur tente d'effectuer une opération non autorisée
 */
@ResponseStatus(HttpStatus.FORBIDDEN)
public class OperationNonAutoriseeException extends RuntimeException {

    public OperationNonAutoriseeException(String message) {
        super(message);
    }

    public OperationNonAutoriseeException(String message, Throwable cause) {
        super(message, cause);
    }

    public OperationNonAutoriseeException(String resourceName, String operation) {
        super(String.format("Opération non autorisée : %s sur %s", operation, resourceName));
    }

    public OperationNonAutoriseeException(String resourceName, Long id, String operation) {
        super(String.format("Opération non autorisée : %s sur %s avec ID %d", operation, resourceName, id));
    }
}
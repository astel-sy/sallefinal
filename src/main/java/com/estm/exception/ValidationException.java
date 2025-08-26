package com.estm.exception;



import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import jakarta.validation.ConstraintViolation;
import java.util.Set;

/**
 * Exception levée lorsque les données de validation échouent
 */
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class ValidationException extends RuntimeException {

    private final Set<ConstraintViolation<?>> constraintViolations;

    public ValidationException(String message) {
        super(message);
        this.constraintViolations = null;
    }

    public ValidationException(String message, Throwable cause) {
        super(message, cause);
        this.constraintViolations = null;
    }

    public ValidationException(Set<ConstraintViolation<?>> constraintViolations) {
        super("Erreur de validation des données");
        this.constraintViolations = constraintViolations;
    }

    public ValidationException(String message, Set<ConstraintViolation<?>> constraintViolations) {
        super(message);
        this.constraintViolations = constraintViolations;
    }

    public Set<ConstraintViolation<?>> getConstraintViolations() {
        return constraintViolations;
    }

    public boolean hasConstraintViolations() {
        return constraintViolations != null && !constraintViolations.isEmpty();
    }
}
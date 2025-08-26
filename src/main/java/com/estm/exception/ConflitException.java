package com.estm.exception;



import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception levée lorsqu'il y a un conflit métier, comme une réservation qui chevauche une autre réservation
 */
@ResponseStatus(HttpStatus.CONFLICT)
public class ConflitException extends RuntimeException {

    public ConflitException(String message) {
        super(message);
    }

    public ConflitException(String message, Throwable cause) {
        super(message, cause);
    }

    public ConflitException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s existe déjà avec %s : '%s'", resourceName, fieldName, fieldValue));
    }

    public ConflitException(String resourceName, String conflictDetails) {
        super(String.format("Conflit pour %s : %s", resourceName, conflictDetails));
    }
}

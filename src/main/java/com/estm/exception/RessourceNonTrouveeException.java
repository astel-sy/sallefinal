package com.estm.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception levée lorsqu'une ressource demandée n'est pas trouvée dans le système
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class RessourceNonTrouveeException extends RuntimeException {

    public RessourceNonTrouveeException(String message) {
        super(message);
    }

    public RessourceNonTrouveeException(String message, Throwable cause) {
        super(message, cause);
    }

    public RessourceNonTrouveeException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s non trouvé avec %s : '%s'", resourceName, fieldName, fieldValue));
    }

    public RessourceNonTrouveeException(Class<?> clazz, Long id) {
        super(String.format("%s non trouvé avec l'ID : %d", clazz.getSimpleName(), id));
    }

    public RessourceNonTrouveeException(Class<?> clazz, String fieldValue) {
        super(String.format("%s non trouvé avec la valeur : %s", clazz.getSimpleName(), fieldValue));
    }
}

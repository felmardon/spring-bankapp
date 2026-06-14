package com.bankapp.exception;

/**
 * Thrown when request validation fails at the web layer.
 *
 * <p>Originally from ch14-webservice.
 */
public class ValidationException extends RuntimeException {

    public ValidationException(String message) {
        super(message);
    }
}

package com.bankapp.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Standardized error response body for the REST API.
 *
 * <p>Replaces the raw exception message strings returned by ch14's
 * {@code @ExceptionHandler} methods with structured JSON.
 */
public record ErrorResponse(
    LocalDateTime timestamp,
    int status,
    String error,
    String message,
    List<String> details
) {
    public ErrorResponse(int status, String error, String message) {
        this(LocalDateTime.now(), status, error, message, List.of());
    }

    public ErrorResponse(int status, String error, String message, List<String> details) {
        this(LocalDateTime.now(), status, error, message, details);
    }
}

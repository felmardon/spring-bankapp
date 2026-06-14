package com.bankapp.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.bankapp.dto.ErrorResponse;
import com.bankapp.exception.NoFixedDepositFoundException;
import com.bankapp.exception.NotEnoughBalanceException;
import com.bankapp.exception.ValidationException;

/**
 * Global exception handler for all REST controllers.
 *
 * <p>Replaces the per-controller {@code @ExceptionHandler} methods
 * scattered across ch12, ch14, and ch15. Returns a consistent
 * {@link ErrorResponse} JSON body for every error type.
 */
@RestControllerAdvice
public class RestExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(RestExceptionHandler.class);

    // ── Bean Validation failures (from @Valid on @RequestBody) ──

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        List<String> fieldErrors = ex.getBindingResult().getFieldErrors().stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .toList();

        log.warn("Validation failed: {}", fieldErrors);

        return ResponseEntity.badRequest().body(
                new ErrorResponse(400, "Validation Failed",
                        "One or more fields are invalid", fieldErrors));
    }

    // ── Custom validation exception (from ch14) ──

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(ValidationException ex) {
        log.warn("ValidationException: {}", ex.getMessage());
        return ResponseEntity.badRequest().body(
                new ErrorResponse(400, "Validation Error", ex.getMessage()));
    }

    // ── Resource not found ──

    @ExceptionHandler(NoFixedDepositFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(NoFixedDepositFoundException ex) {
        log.warn("Not found: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ErrorResponse(404, "Not Found", ex.getMessage()));
    }

    // ── Insufficient balance ──

    @ExceptionHandler(NotEnoughBalanceException.class)
    public ResponseEntity<ErrorResponse> handleInsufficientBalance(NotEnoughBalanceException ex) {
        log.warn("Insufficient balance: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new ErrorResponse(409, "Insufficient Balance", ex.getMessage()));
    }

    // ── Bad arguments (e.g., account not found) ──

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleBadArgument(IllegalArgumentException ex) {
        log.warn("Bad argument: {}", ex.getMessage());
        return ResponseEntity.badRequest().body(
                new ErrorResponse(400, "Bad Request", ex.getMessage()));
    }

    // ── Catch-all ──

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {
        log.error("Unhandled exception", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                new ErrorResponse(500, "Internal Server Error",
                        "An unexpected error occurred"));
    }
}

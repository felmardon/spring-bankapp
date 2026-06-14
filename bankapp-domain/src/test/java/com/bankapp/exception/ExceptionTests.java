package com.bankapp.exception;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

/**
 * Unit tests for custom exceptions.
 */
@DisplayName("Exception Tests")
class ExceptionTests {

    @Test
    @DisplayName("NoFixedDepositFoundException with message")
    void testNoFixedDepositFoundExceptionMessage() {
        String message = "Custom message";
        NoFixedDepositFoundException ex = new NoFixedDepositFoundException(message);

        assertEquals(message, ex.getMessage());
    }

    @Test
    @DisplayName("NoFixedDepositFoundException with ID")
    void testNoFixedDepositFoundExceptionId() {
        NoFixedDepositFoundException ex = new NoFixedDepositFoundException(123L);

        assertTrue(ex.getMessage().contains("123"));
        assertTrue(ex.getMessage().contains("No fixed deposit found"));
    }

    @Test
    @DisplayName("NotEnoughBalanceException with message")
    void testNotEnoughBalanceExceptionMessage() {
        String message = "Insufficient funds";
        NotEnoughBalanceException ex = new NotEnoughBalanceException(message);

        assertEquals(message, ex.getMessage());
    }

    @Test
    @DisplayName("NotEnoughBalanceException with details")
    void testNotEnoughBalanceExceptionDetails() {
        NotEnoughBalanceException ex = new NotEnoughBalanceException(1L, 50_000, 10_000);

        assertTrue(ex.getMessage().contains("1"));
        assertTrue(ex.getMessage().contains("50000"));
        assertTrue(ex.getMessage().contains("10000"));
    }

    @Test
    @DisplayName("ValidationException")
    void testValidationException() {
        String message = "Validation failed";
        ValidationException ex = new ValidationException(message);

        assertEquals(message, ex.getMessage());
    }
}


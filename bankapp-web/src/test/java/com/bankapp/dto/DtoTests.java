package com.bankapp.dto;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

/**
 * Unit tests for DTO classes.
 */
@DisplayName("DTO Tests")
class DtoTests {

    @Test
    @DisplayName("BankAccountRequest should be instantiable")
    void testBankAccountRequestInstantiable() {
        BankAccountRequest request = new BankAccountRequest(100_000);
        assertNotNull(request);
        assertEquals(100_000, request.initialBalance());
    }

    @Test
    @DisplayName("BankAccountRequest should have validation annotations")
    void testBankAccountRequestHasValidationAnnotations() throws NoSuchFieldException {
        assertNotNull(BankAccountRequest.class.getDeclaredField("initialBalance")
                .getAnnotation(jakarta.validation.constraints.NotNull.class));
        assertNotNull(BankAccountRequest.class.getDeclaredField("initialBalance")
                .getAnnotation(jakarta.validation.constraints.Min.class));
    }

    @Test
    @DisplayName("FixedDepositRequest should be instantiable")
    void testFixedDepositRequestInstantiable() {
        FixedDepositRequest request = new FixedDepositRequest(1L, 10_000, 12, "test@example.com");
        assertNotNull(request);
        assertEquals(1L, request.accountId());
        assertEquals(10_000, request.amount());
        assertEquals(12, request.tenure());
        assertEquals("test@example.com", request.email());
    }

    @Test
    @DisplayName("FixedDepositRequest should have validation annotations")
    void testFixedDepositRequestHasValidationAnnotations() throws NoSuchFieldException {
        assertNotNull(FixedDepositRequest.class.getDeclaredField("accountId")
                .getAnnotation(jakarta.validation.constraints.NotNull.class));
        assertNotNull(FixedDepositRequest.class.getDeclaredField("amount")
                .getAnnotation(jakarta.validation.constraints.Min.class));
        assertNotNull(FixedDepositRequest.class.getDeclaredField("email")
                .getAnnotation(jakarta.validation.constraints.Email.class));
    }

    @Test
    @DisplayName("ErrorResponse should be instantiable with all parameters")
    void testErrorResponseInstantiableWithAllParams() {
        LocalDateTime timestamp = LocalDateTime.now();
        ErrorResponse response = new ErrorResponse(timestamp, 400, "Error", "Message", List.of("detail"));
        
        assertNotNull(response);
        assertEquals(400, response.status());
        assertEquals("Error", response.error());
        assertEquals("Message", response.message());
        assertEquals(1, response.details().size());
    }

    @Test
    @DisplayName("ErrorResponse should be instantiable with three parameters")
    void testErrorResponseInstantiableWithThreeParams() {
        ErrorResponse response = new ErrorResponse(400, "Error", "Message");
        
        assertNotNull(response);
        assertEquals(400, response.status());
        assertEquals("Error", response.error());
        assertEquals("Message", response.message());
        assertTrue(response.details().isEmpty());
    }

    @Test
    @DisplayName("ErrorResponse should be instantiable with four parameters")
    void testErrorResponseInstantiableWithFourParams() {
        ErrorResponse response = new ErrorResponse(400, "Error", "Message", List.of("detail1", "detail2"));
        
        assertNotNull(response);
        assertEquals(400, response.status());
        assertEquals("Error", response.error());
        assertEquals("Message", response.message());
        assertEquals(2, response.details().size());
    }
}

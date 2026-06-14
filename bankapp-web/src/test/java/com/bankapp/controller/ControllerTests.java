package com.bankapp.controller;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.web.bind.annotation.*;

/**
 * Unit tests for controller classes.
 */
@DisplayName("Controller Tests")
class ControllerTests {

    @Test
    @DisplayName("BankAccountRestController should be instantiable")
    void testBankAccountRestControllerInstantiable() {
        BankAccountRestController controller = new BankAccountRestController(null);
        assertNotNull(controller);
    }

    @Test
    @DisplayName("BankAccountRestController should be annotated with @RestController")
    void testBankAccountRestControllerHasRestControllerAnnotation() {
        assertTrue(BankAccountRestController.class.isAnnotationPresent(RestController.class));
    }

    @Test
    @DisplayName("BankAccountRestController should have @RequestMapping")
    void testBankAccountRestControllerHasRequestMappingAnnotation() {
        assertTrue(BankAccountRestController.class.isAnnotationPresent(RequestMapping.class));
        RequestMapping mapping = BankAccountRestController.class.getAnnotation(RequestMapping.class);
        assertEquals("/api/accounts", mapping.value()[0]);
    }

    @Test
    @DisplayName("FixedDepositRestController should be instantiable")
    void testFixedDepositRestControllerInstantiable() {
        FixedDepositRestController controller = new FixedDepositRestController(null, null);
        assertNotNull(controller);
    }

    @Test
    @DisplayName("FixedDepositRestController should be annotated with @RestController")
    void testFixedDepositRestControllerHasRestControllerAnnotation() {
        assertTrue(FixedDepositRestController.class.isAnnotationPresent(RestController.class));
    }

    @Test
    @DisplayName("FixedDepositRestController should have @RequestMapping")
    void testFixedDepositRestControllerHasRequestMappingAnnotation() {
        assertTrue(FixedDepositRestController.class.isAnnotationPresent(RequestMapping.class));
        RequestMapping mapping = FixedDepositRestController.class.getAnnotation(RequestMapping.class);
        assertEquals("/api/fixed-deposits", mapping.value()[0]);
    }

    @Test
    @DisplayName("RestExceptionHandler should be instantiable")
    void testRestExceptionHandlerInstantiable() {
        RestExceptionHandler handler = new RestExceptionHandler();
        assertNotNull(handler);
    }

    @Test
    @DisplayName("RestExceptionHandler should be annotated with @RestControllerAdvice")
    void testRestExceptionHandlerHasRestControllerAdviceAnnotation() {
        assertTrue(RestExceptionHandler.class.isAnnotationPresent(RestControllerAdvice.class));
    }
}

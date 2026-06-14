package com.bankapp.reactive.controller;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

/**
 * Unit tests for reactive controller classes.
 */
@DisplayName("Reactive Controller Tests")
class ControllerTests {

    @Test
    @DisplayName("BankAccountReactiveController should be instantiable")
    void testBankAccountReactiveControllerInstantiable() {
        BankAccountReactiveController controller = new BankAccountReactiveController(null);
        assertNotNull(controller);
    }

    @Test
    @DisplayName("BankAccountReactiveController should be annotated with @RestController")
    void testBankAccountReactiveControllerHasRestControllerAnnotation() {
        assertTrue(BankAccountReactiveController.class.isAnnotationPresent(RestController.class));
    }

    @Test
    @DisplayName("BankAccountReactiveController should have @RequestMapping")
    void testBankAccountReactiveControllerHasRequestMappingAnnotation() {
        assertTrue(BankAccountReactiveController.class.isAnnotationPresent(RequestMapping.class));
        RequestMapping mapping = BankAccountReactiveController.class.getAnnotation(RequestMapping.class);
        assertEquals("/api/bankaccount", mapping.value()[0]);
    }

    @Test
    @DisplayName("BankAccountReactiveController should have create endpoint")
    void testBankAccountReactiveControllerHasCreateEndpoint() throws NoSuchMethodException {
        assertNotNull(BankAccountReactiveController.class.getMethod("create", 
                com.bankapp.reactive.domain.BankAccountDetails.class));
        assertTrue(BankAccountReactiveController.class.getMethod("create", 
                com.bankapp.reactive.domain.BankAccountDetails.class)
                .isAnnotationPresent(PostMapping.class));
    }

    @Test
    @DisplayName("BankAccountReactiveController should have save endpoint")
    void testBankAccountReactiveControllerHasSaveEndpoint() throws NoSuchMethodException {
        assertNotNull(BankAccountReactiveController.class.getMethod("save", 
                com.bankapp.reactive.domain.BankAccountDetails.class));
        assertTrue(BankAccountReactiveController.class.getMethod("save", 
                com.bankapp.reactive.domain.BankAccountDetails.class)
                .isAnnotationPresent(PostMapping.class));
    }

    @Test
    @DisplayName("BankAccountReactiveController should have findOne endpoint")
    void testBankAccountReactiveControllerHasFindOneEndpoint() throws NoSuchMethodException {
        assertNotNull(BankAccountReactiveController.class.getMethod("findOne", String.class));
        assertTrue(BankAccountReactiveController.class.getMethod("findOne", String.class)
                .isAnnotationPresent(GetMapping.class));
    }

    @Test
    @DisplayName("BankAccountReactiveController should have findByBalance endpoint")
    void testBankAccountReactiveControllerHasFindByBalanceEndpoint() throws NoSuchMethodException {
        assertNotNull(BankAccountReactiveController.class.getMethod("findByBalance", int.class));
        assertTrue(BankAccountReactiveController.class.getMethod("findByBalance", int.class)
                .isAnnotationPresent(GetMapping.class));
    }

    @Test
    @DisplayName("BankAccountReactiveController should have addFixedDeposit endpoint")
    void testBankAccountReactiveControllerHasAddFixedDepositEndpoint() throws NoSuchMethodException {
        assertNotNull(BankAccountReactiveController.class.getMethod("addFixedDeposit", String.class, int.class));
        assertTrue(BankAccountReactiveController.class.getMethod("addFixedDeposit", String.class, int.class)
                .isAnnotationPresent(PutMapping.class));
    }
}

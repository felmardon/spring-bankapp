package com.bankapp;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import com.bankapp.controller.BankAccountRestController;
import com.bankapp.controller.FixedDepositRestController;
import com.bankapp.service.BankAccountService;
import com.bankapp.service.FixedDepositService;

/**
 * Integration tests for the entire Spring Boot application.
 */
@SpringBootTest
@DisplayName("BankApplication Integration Tests")
class BankApplicationIntegrationTest {

    @Autowired
    private ApplicationContext applicationContext;

    @Test
    @DisplayName("Application context should load successfully")
    void testApplicationContextLoads() {
        assertNotNull(applicationContext);
    }

    @Test
    @DisplayName("BankAccountService bean should exist")
    void testBankAccountServiceBeanExists() {
        BankAccountService service = applicationContext.getBean(BankAccountService.class);
        assertNotNull(service);
    }

    @Test
    @DisplayName("FixedDepositService bean should exist")
    void testFixedDepositServiceBeanExists() {
        FixedDepositService service = applicationContext.getBean(FixedDepositService.class);
        assertNotNull(service);
    }

    @Test
    @DisplayName("BankAccountRestController bean should exist")
    void testBankAccountControllerBeanExists() {
        BankAccountRestController controller = applicationContext.getBean(BankAccountRestController.class);
        assertNotNull(controller);
    }

    @Test
    @DisplayName("FixedDepositRestController bean should exist")
    void testFixedDepositControllerBeanExists() {
        FixedDepositRestController controller = applicationContext.getBean(FixedDepositRestController.class);
        assertNotNull(controller);
    }
}


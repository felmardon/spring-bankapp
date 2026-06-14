package com.bankapp.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

/**
 * Unit tests for domain models.
 */
@DisplayName("Domain Model Tests")
class DomainModelTests {

    @Test
    @DisplayName("BankAccountDetails constructor with balance")
    void testBankAccountDetailsConstructor() {
        BankAccountDetails account = new BankAccountDetails(100_000);

        assertEquals(100_000, account.getBalanceAmount());
        assertNull(account.getAccountId());
    }

    @Test
    @DisplayName("BankAccountDetails should add fixed deposit")
    void testBankAccountDetailsAddFixedDeposit() {
        BankAccountDetails account = new BankAccountDetails(100_000);
        FixedDepositDetails fd = new FixedDepositDetails(10_000, 12, "test@example.com");

        account.addFixedDeposit(fd);

        assertEquals(1, account.getFixedDeposits().size());
        assertEquals(account, fd.getBankAccount());
    }

    @Test
    @DisplayName("BankAccountDetails should remove fixed deposit")
    void testBankAccountDetailsRemoveFixedDeposit() {
        BankAccountDetails account = new BankAccountDetails(100_000);
        FixedDepositDetails fd = new FixedDepositDetails(10_000, 12, "test@example.com");

        account.addFixedDeposit(fd);
        account.removeFixedDeposit(fd);

        assertEquals(0, account.getFixedDeposits().size());
        assertNull(fd.getBankAccount());
    }

    @Test
    @DisplayName("FixedDepositDetails constructor")
    void testFixedDepositDetailsConstructor() {
        FixedDepositDetails fd = new FixedDepositDetails(10_000, 12, "test@example.com");

        assertEquals(10_000, fd.getFdAmount());
        assertEquals(12, fd.getTenure());
        assertEquals("test@example.com", fd.getEmail());
    }

    @Test
    @DisplayName("FixedDepositDetails should check if active")
    void testFixedDepositDetailsIsActive() {
        FixedDepositDetails fd = new FixedDepositDetails(10_000, 12, "test@example.com");
        fd.setActive("Y");

        assertTrue(fd.isActive());

        fd.setActive("N");
        assertFalse(fd.isActive());

        fd.setActive("y");
        assertTrue(fd.isActive());
    }

    @Test
    @DisplayName("CustomerRegistrationDetails constructor")
    void testCustomerRegistrationDetailsConstructor() {
        CustomerRegistrationDetails crd = new CustomerRegistrationDetails(
                "ACC123", "123 Main St", "CARD456");

        assertEquals("ACC123", crd.getAccountNumber());
        assertEquals("123 Main St", crd.getAddress());
        assertEquals("CARD456", crd.getCardNumber());
    }

    @Test
    @DisplayName("CustomerRequestDetails constructor")
    void testCustomerRequestDetailsConstructor() {
        CustomerRequestDetails crd = new CustomerRequestDetails(
                "COMPLAINT", "Service issue", "CUSTOMER_SUPPORT");

        assertEquals("COMPLAINT", crd.getType());
        assertEquals("Service issue", crd.getDescription());
        assertEquals("CUSTOMER_SUPPORT", crd.getCategory());
    }

    @Test
    @DisplayName("Domain entities should be equal by ID")
    void testDomainEntityEquality() {
        BankAccountDetails account1 = new BankAccountDetails(100_000);
        account1.setAccountId(1L);

        BankAccountDetails account2 = new BankAccountDetails(50_000);
        account2.setAccountId(1L);

        assertEquals(account1, account2);
    }

    @Test
    @DisplayName("Domain entities with null IDs should not be equal")
    void testDomainEntityInequalityNullId() {
        BankAccountDetails account1 = new BankAccountDetails(100_000);
        BankAccountDetails account2 = new BankAccountDetails(100_000);

        assertNotEquals(account1, account2);
    }

    @Test
    @DisplayName("Domain entities should have consistent hashCode")
    void testDomainEntityHashCode() {
        BankAccountDetails account1 = new BankAccountDetails(100_000);
        account1.setAccountId(1L);

        BankAccountDetails account2 = new BankAccountDetails(50_000);
        account2.setAccountId(1L);

        assertEquals(account1.hashCode(), account2.hashCode());
    }

    @Test
    @DisplayName("FixedDepositDetails should have proper toString")
    void testFixedDepositDetailsToString() {
        FixedDepositDetails fd = new FixedDepositDetails(10_000, 12, "test@example.com");
        fd.setFixedDepositId(1L);

        String toString = fd.toString();

        assertTrue(toString.contains("FixedDepositDetails"));
        assertTrue(toString.contains("1"));
        assertTrue(toString.contains("10000"));
    }
}


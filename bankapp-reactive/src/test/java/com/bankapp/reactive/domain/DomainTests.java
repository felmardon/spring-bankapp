package com.bankapp.reactive.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Unit tests for reactive domain models.
 */
@DisplayName("Reactive Domain Model Tests")
class DomainTests {

    @Test
    @DisplayName("BankAccountDetails default constructor")
    void testBankAccountDetailsDefaultConstructor() {
        BankAccountDetails account = new BankAccountDetails();
        assertNotNull(account);
    }

    @Test
    @DisplayName("BankAccountDetails constructor with balance")
    void testBankAccountDetailsConstructorWithBalance() {
        BankAccountDetails account = new BankAccountDetails(100_000);
        assertEquals(100_000, account.getBalance());
        assertNotNull(account.getLastTransactionTimestamp());
    }

    @Test
    @DisplayName("BankAccountDetails should be annotated with @Document")
    void testBankAccountDetailsHasDocumentAnnotation() {
        assertTrue(BankAccountDetails.class.isAnnotationPresent(Document.class));
    }

    @Test
    @DisplayName("BankAccountDetails should have @Id on accountId")
    void testBankAccountDetailsAccountIdHasIdAnnotation() throws NoSuchFieldException {
        assertTrue(BankAccountDetails.class.getDeclaredField("accountId")
                .isAnnotationPresent(Id.class));
    }

    @Test
    @DisplayName("BankAccountDetails should add fixed deposit")
    void testBankAccountDetailsAddFixedDeposit() {
        BankAccountDetails account = new BankAccountDetails(100_000);
        FixedDepositDetails fd = new FixedDepositDetails(10_000, 12);

        account.addFixedDeposit(fd);

        assertEquals(1, account.getFixedDeposits().size());
    }

    @Test
    @DisplayName("FixedDepositDetails default constructor")
    void testFixedDepositDetailsDefaultConstructor() {
        FixedDepositDetails fd = new FixedDepositDetails();
        assertNotNull(fd);
        assertNotNull(fd.getFixedDepositId());
    }

    @Test
    @DisplayName("FixedDepositDetails constructor with amount and tenure")
    void testFixedDepositDetailsConstructorWithAmountAndTenure() {
        FixedDepositDetails fd = new FixedDepositDetails(10_000, 12);
        assertEquals(10_000, fd.getFdAmount());
        assertEquals(12, fd.getTenure());
        assertEquals("Y", fd.getActive());
        assertNotNull(fd.getFdCreationDate());
    }

    @Test
    @DisplayName("FixedDepositDetails should have @Id on fixedDepositId")
    void testFixedDepositDetailsFixedDepositIdHasIdAnnotation() throws NoSuchFieldException {
        assertTrue(FixedDepositDetails.class.getDeclaredField("fixedDepositId")
                .isAnnotationPresent(Id.class));
    }
}

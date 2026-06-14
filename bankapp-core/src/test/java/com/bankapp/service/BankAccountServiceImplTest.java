package com.bankapp.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.bankapp.domain.BankAccountDetails;
import com.bankapp.exception.NotEnoughBalanceException;
import com.bankapp.repository.BankAccountRepository;

/**
 * Unit tests for {@link BankAccountServiceImpl}.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("BankAccountService Tests")
class BankAccountServiceImplTest {

    @Mock
    private BankAccountRepository bankAccountRepository;

    @InjectMocks
    private BankAccountServiceImpl bankAccountService;

    private BankAccountDetails testAccount;

    @BeforeEach
    void setUp() {
        testAccount = new BankAccountDetails(100_000);
        testAccount.setAccountId(1L);
    }

    @Test
    @DisplayName("Should create a bank account successfully")
    void testCreateBankAccount() {
        when(bankAccountRepository.save(any(BankAccountDetails.class)))
                .thenReturn(testAccount);

        BankAccountDetails result = bankAccountService.createBankAccount(testAccount);

        assertNotNull(result);
        assertEquals(100_000, result.getBalanceAmount());
        assertEquals(1L, result.getAccountId());
        verify(bankAccountRepository, times(1)).save(any(BankAccountDetails.class));
    }

    @Test
    @DisplayName("Should find account by ID")
    void testFindById() {
        when(bankAccountRepository.findById(1L))
                .thenReturn(Optional.of(testAccount));

        Optional<BankAccountDetails> result = bankAccountService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(100_000, result.get().getBalanceAmount());
        verify(bankAccountRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should return empty when account not found")
    void testFindByIdNotFound() {
        when(bankAccountRepository.findById(999L))
                .thenReturn(Optional.empty());

        Optional<BankAccountDetails> result = bankAccountService.findById(999L);

        assertFalse(result.isPresent());
    }

    @Test
    @DisplayName("Should find all accounts")
    void testFindAll() {
        BankAccountDetails account2 = new BankAccountDetails(50_000);
        account2.setAccountId(2L);
        List<BankAccountDetails> accounts = new ArrayList<>();
        accounts.add(testAccount);
        accounts.add(account2);

        when(bankAccountRepository.findAll()).thenReturn(accounts);

        List<BankAccountDetails> result = bankAccountService.findAll();

        assertEquals(2, result.size());
        verify(bankAccountRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should subtract amount from account successfully")
    void testSubtractFromAccount() {
        when(bankAccountRepository.findById(1L))
                .thenReturn(Optional.of(testAccount));
        when(bankAccountRepository.save(any(BankAccountDetails.class)))
                .thenReturn(testAccount);

        bankAccountService.subtractFromAccount(1L, 10_000);

        assertEquals(90_000, testAccount.getBalanceAmount());
        verify(bankAccountRepository, times(1)).findById(1L);
        verify(bankAccountRepository, times(1)).save(any(BankAccountDetails.class));
    }

    @Test
    @DisplayName("Should throw exception when balance is insufficient")
    void testSubtractFromAccountInsufficientBalance() {
        when(bankAccountRepository.findById(1L))
                .thenReturn(Optional.of(testAccount));

        assertThrows(NotEnoughBalanceException.class, () ->
                bankAccountService.subtractFromAccount(1L, 150_000));

        verify(bankAccountRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should throw exception when account not found during subtraction")
    void testSubtractFromAccountNotFound() {
        when(bankAccountRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () ->
                bankAccountService.subtractFromAccount(999L, 10_000));
    }
}


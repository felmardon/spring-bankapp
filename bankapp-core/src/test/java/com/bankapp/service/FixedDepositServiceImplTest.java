package com.bankapp.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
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
import org.springframework.context.ApplicationEventPublisher;

import com.bankapp.domain.BankAccountDetails;
import com.bankapp.domain.FixedDepositDetails;
import com.bankapp.exception.NoFixedDepositFoundException;
import com.bankapp.exception.NotEnoughBalanceException;
import com.bankapp.repository.BankAccountRepository;
import com.bankapp.repository.FixedDepositRepository;

/**
 * Unit tests for {@link FixedDepositServiceImpl}.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("FixedDepositService Tests")
class FixedDepositServiceImplTest {

    @Mock
    private FixedDepositRepository fixedDepositRepository;

    @Mock
    private BankAccountRepository bankAccountRepository;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private FixedDepositServiceImpl fixedDepositService;

    private BankAccountDetails testAccount;
    private FixedDepositDetails testFixedDeposit;

    @BeforeEach
    void setUp() {
        testAccount = new BankAccountDetails(100_000);
        testAccount.setAccountId(1L);

        testFixedDeposit = new FixedDepositDetails(10_000, 12, "test@example.com");
        testFixedDeposit.setFixedDepositId(1L);
        testFixedDeposit.setBankAccount(testAccount);
    }

    @Test
    @DisplayName("Should create a fixed deposit successfully")
    void testCreateFixedDeposit() {
        when(bankAccountRepository.findById(1L))
                .thenReturn(Optional.of(testAccount));
        when(fixedDepositRepository.save(any(FixedDepositDetails.class)))
                .thenReturn(testFixedDeposit);

        FixedDepositDetails result = fixedDepositService.createFixedDeposit(testFixedDeposit);

        assertNotNull(result);
        assertEquals(10_000, result.getFdAmount());
        assertEquals(12, result.getTenure());
        verify(fixedDepositRepository, times(1)).save(any(FixedDepositDetails.class));
        verify(eventPublisher, times(1)).publishEvent(any());
    }

    @Test
    @DisplayName("Should throw exception when creating deposit with insufficient balance")
    void testCreateFixedDepositInsufficientBalance() {
        testAccount.setBalanceAmount(5_000);
        when(bankAccountRepository.findById(1L))
                .thenReturn(Optional.of(testAccount));

        assertThrows(NotEnoughBalanceException.class, () ->
                fixedDepositService.createFixedDeposit(testFixedDeposit));

        verify(fixedDepositRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should get fixed deposit by ID")
    void testGetFixedDeposit() {
        when(fixedDepositRepository.findById(1L))
                .thenReturn(Optional.of(testFixedDeposit));

        FixedDepositDetails result = fixedDepositService.getFixedDeposit(1L);

        assertNotNull(result);
        assertEquals(1L, result.getFixedDepositId());
        assertEquals(10_000, result.getFdAmount());
    }

    @Test
    @DisplayName("Should throw exception when fixed deposit not found")
    void testGetFixedDepositNotFound() {
        when(fixedDepositRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(NoFixedDepositFoundException.class, () ->
                fixedDepositService.getFixedDeposit(999L));
    }

    @Test
    @DisplayName("Should edit fixed deposit successfully")
    void testEditFixedDeposit() {
        FixedDepositDetails updated = new FixedDepositDetails(15_000, 24, "newemail@example.com");
        updated.setFixedDepositId(1L);

        when(fixedDepositRepository.findById(1L))
                .thenReturn(Optional.of(testFixedDeposit));
        when(fixedDepositRepository.save(any(FixedDepositDetails.class)))
                .thenReturn(testFixedDeposit);

        fixedDepositService.editFixedDeposit(updated);

        assertEquals(15_000, testFixedDeposit.getFdAmount());
        assertEquals(24, testFixedDeposit.getTenure());
        verify(fixedDepositRepository, times(1)).save(any(FixedDepositDetails.class));
    }

    @Test
    @DisplayName("Should close fixed deposit successfully")
    void testCloseFixedDeposit() {
        when(fixedDepositRepository.findById(1L))
                .thenReturn(Optional.of(testFixedDeposit));
        when(fixedDepositRepository.save(any(FixedDepositDetails.class)))
                .thenReturn(testFixedDeposit);

        fixedDepositService.closeFixedDeposit(1L);

        assertEquals("N", testFixedDeposit.getActive());
        verify(fixedDepositRepository, times(1)).save(any(FixedDepositDetails.class));
    }

    @Test
    @DisplayName("Should get all fixed deposits")
    void testGetFixedDeposits() {
        List<FixedDepositDetails> deposits = new ArrayList<>();
        deposits.add(testFixedDeposit);

        when(fixedDepositRepository.findAll()).thenReturn(deposits);

        List<FixedDepositDetails> result = fixedDepositService.getFixedDeposits();

        assertEquals(1, result.size());
        verify(fixedDepositRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should find deposits by bank account")
    void testFindByBankAccount() {
        List<FixedDepositDetails> deposits = new ArrayList<>();
        deposits.add(testFixedDeposit);

        when(fixedDepositRepository.findByBankAccountAccountId(1L))
                .thenReturn(deposits);

        List<FixedDepositDetails> result = fixedDepositService.findByBankAccount(1L);

        assertEquals(1, result.size());
        verify(fixedDepositRepository, times(1)).findByBankAccountAccountId(1L);
    }

    @Test
    @DisplayName("Should find deposits by tenure")
    void testFindByTenure() {
        List<FixedDepositDetails> deposits = new ArrayList<>();
        deposits.add(testFixedDeposit);

        when(fixedDepositRepository.findByTenure(12)).thenReturn(deposits);

        List<FixedDepositDetails> result = fixedDepositService.findByTenure(12);

        assertEquals(1, result.size());
        verify(fixedDepositRepository, times(1)).findByTenure(12);
    }

    @Test
    @DisplayName("Should count total deposits")
    void testCount() {
        when(fixedDepositRepository.count()).thenReturn(5L);

        long result = fixedDepositService.count();

        assertEquals(5L, result);
        verify(fixedDepositRepository, times(1)).count();
    }

    @Test
    @DisplayName("Should count deposits by tenure")
    void testCountByTenure() {
        when(fixedDepositRepository.countByTenure(12)).thenReturn(3L);

        long result = fixedDepositService.countByTenure(12);

        assertEquals(3L, result);
        verify(fixedDepositRepository, times(1)).countByTenure(12);
    }
}


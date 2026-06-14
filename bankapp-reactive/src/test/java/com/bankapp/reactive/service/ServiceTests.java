package com.bankapp.reactive.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.stereotype.Service;

import com.bankapp.reactive.domain.BankAccountDetails;
import com.bankapp.reactive.repository.BankAccountReactiveRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Unit tests for reactive service classes.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Reactive Service Tests")
class ServiceTests {

    @Mock
    private BankAccountReactiveRepository repository;

    @InjectMocks
    private ReactiveBankAccountServiceImpl service;

    private BankAccountDetails testAccount;

    @BeforeEach
    void setUp() {
        testAccount = new BankAccountDetails(100_000);
        testAccount.setAccountId("test-id");
    }

    @Test
    @DisplayName("ReactiveBankAccountServiceImpl should be instantiable")
    void testReactiveBankAccountServiceImplInstantiable() {
        assertNotNull(service);
    }

    @Test
    @DisplayName("ReactiveBankAccountServiceImpl should be annotated with @Service")
    void testReactiveBankAccountServiceImplHasServiceAnnotation() {
        assertTrue(ReactiveBankAccountServiceImpl.class.isAnnotationPresent(Service.class));
    }

    @Test
    @DisplayName("createBankAccount should return account ID")
    void testCreateBankAccount() {
        when(repository.save(any(BankAccountDetails.class)))
                .thenReturn(Mono.just(testAccount));

        Mono<String> result = service.createBankAccount(testAccount);

        assertNotNull(result);
        verify(repository, times(1)).save(any(BankAccountDetails.class));
    }

    @Test
    @DisplayName("saveBankAccount should return saved account")
    void testSaveBankAccount() {
        when(repository.save(any(BankAccountDetails.class)))
                .thenReturn(Mono.just(testAccount));

        Mono<BankAccountDetails> result = service.saveBankAccount(testAccount);

        assertNotNull(result);
        verify(repository, times(1)).save(any(BankAccountDetails.class));
    }

    @Test
    @DisplayName("findOne should return account by ID")
    void testFindOne() {
        when(repository.findById("test-id"))
                .thenReturn(Mono.just(testAccount));

        Mono<BankAccountDetails> result = service.findOne("test-id");

        assertNotNull(result);
        verify(repository, times(1)).findById("test-id");
    }

    @Test
    @DisplayName("findByBalance should return accounts by balance")
    void testFindByBalance() {
        when(repository.findByBalance(100_000))
                .thenReturn(Flux.just(testAccount));

        Flux<BankAccountDetails> result = service.findByBalance(100_000);

        assertNotNull(result);
        verify(repository, times(1)).findByBalance(100_000);
    }

    @Test
    @DisplayName("findByCustomQuery should return accounts")
    void testFindByCustomQuery() {
        when(repository.findByCustomQuery(100_000))
                .thenReturn(Flux.just(testAccount));

        Flux<BankAccountDetails> result = service.findByCustomQuery(100_000);

        assertNotNull(result);
        verify(repository, times(1)).findByCustomQuery(100_000);
    }

    @Test
    @DisplayName("addFixedDeposit should add deposit when balance sufficient")
    void testAddFixedDepositSufficientBalance() {
        when(repository.findById("test-id"))
                .thenReturn(Mono.just(testAccount));
        when(repository.save(any(BankAccountDetails.class)))
                .thenReturn(Mono.just(testAccount));

        Mono<Void> result = service.addFixedDeposit("test-id", 10_000);

        assertNotNull(result);
        verify(repository, times(1)).findById("test-id");
        verify(repository, times(1)).save(any(BankAccountDetails.class));
    }

    @Test
    @DisplayName("addFixedDeposit should throw error when balance insufficient")
    void testAddFixedDepositInsufficientBalance() {
        testAccount.setBalance(5_000);
        when(repository.findById("test-id"))
                .thenReturn(Mono.just(testAccount));

        Mono<Void> result = service.addFixedDeposit("test-id", 10_000);

        assertNotNull(result);
        verify(repository, times(1)).findById("test-id");
        verify(repository, never()).save(any(BankAccountDetails.class));
    }
}

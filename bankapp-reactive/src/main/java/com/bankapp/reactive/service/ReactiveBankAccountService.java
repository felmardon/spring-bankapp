package com.bankapp.reactive.service;

import com.bankapp.reactive.domain.BankAccountDetails;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Reactive service contract. From ch19's BankAccountService.
 */
public interface ReactiveBankAccountService {

    Mono<String> createBankAccount(BankAccountDetails account);

    Mono<BankAccountDetails> saveBankAccount(BankAccountDetails account);

    Mono<BankAccountDetails> findOne(String id);

    Flux<BankAccountDetails> findByBalance(int balance);

    Flux<BankAccountDetails> findByCustomQuery(int balance);

    Mono<Void> addFixedDeposit(String bankAccountId, int amount);
}

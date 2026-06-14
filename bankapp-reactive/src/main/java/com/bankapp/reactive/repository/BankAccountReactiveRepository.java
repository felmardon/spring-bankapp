package com.bankapp.reactive.repository;

import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.bankapp.reactive.domain.BankAccountDetails;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Reactive MongoDB repository for bank accounts.
 * Consolidated from ch19's BankAccountReactorRepository.
 */
public interface BankAccountReactiveRepository
        extends ReactiveMongoRepository<BankAccountDetails, String> {

    Mono<Long> countByBalance(int balance);

    Flux<BankAccountDetails> findByBalance(int balance);

    Flux<BankAccountDetails> removeByBalance(int balance);

    Flux<BankAccountDetails> findByFixedDepositsTenureLessThan(int tenure);

    Flux<BankAccountDetails> findByFixedDepositsFdAmountGreaterThan(int fdAmount);

    Flux<BankAccountDetails> findTop2ByOrderByFixedDepositsFdCreationDateDesc();

    Flux<BankAccountDetails> findTop2ByFixedDepositsTenure(int tenure);

    @Query("{ 'balance' : {'$lte' : ?0} }")
    Flux<BankAccountDetails> findByCustomQuery(int balance);
}

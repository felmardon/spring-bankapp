package com.bankapp.reactive.service;

import java.util.Date;

import org.springframework.stereotype.Service;

import com.bankapp.reactive.domain.BankAccountDetails;
import com.bankapp.reactive.domain.FixedDepositDetails;
import com.bankapp.reactive.repository.BankAccountReactiveRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Reactive service implementation.
 * Consolidated from ch19's BankAccountServiceImpl.
 */
@Service
public class ReactiveBankAccountServiceImpl implements ReactiveBankAccountService {

    private final BankAccountReactiveRepository repository;

    public ReactiveBankAccountServiceImpl(BankAccountReactiveRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<String> createBankAccount(BankAccountDetails account) {
        return repository.save(account).map(BankAccountDetails::getAccountId);
    }

    @Override
    public Mono<BankAccountDetails> saveBankAccount(BankAccountDetails account) {
        return repository.save(account);
    }

    @Override
    public Mono<BankAccountDetails> findOne(String id) {
        return repository.findById(id);
    }

    @Override
    public Flux<BankAccountDetails> findByBalance(int balance) {
        return repository.findByBalance(balance);
    }

    @Override
    public Flux<BankAccountDetails> findByCustomQuery(int balance) {
        return repository.findByCustomQuery(balance);
    }

    @Override
    public Mono<Void> addFixedDeposit(String bankAccountId, int amount) {
        return repository.findById(bankAccountId)
                .flatMap(account -> {
                    if (account.getBalance() < amount) {
                        return Mono.error(new RuntimeException(
                                "Insufficient balance in account " + bankAccountId));
                    }
                    FixedDepositDetails fd = new FixedDepositDetails(amount, 12);
                    account.addFixedDeposit(fd);
                    account.setBalance(account.getBalance() - amount);
                    account.setLastTransactionTimestamp(new Date());
                    return repository.save(account);
                })
                .then();
    }
}

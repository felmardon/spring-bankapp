package com.bankapp.service;

import java.util.List;
import java.util.Optional;

import com.bankapp.domain.BankAccountDetails;

/**
 * Service contract for bank account operations.
 *
 * <p>Consolidated from ch09 and ch10 {@code BankAccountService}.
 */
public interface BankAccountService {

    BankAccountDetails createBankAccount(BankAccountDetails bankAccountDetails);

    Optional<BankAccountDetails> findById(Long accountId);

    List<BankAccountDetails> findAll();

    void subtractFromAccount(Long accountId, int amount);
}

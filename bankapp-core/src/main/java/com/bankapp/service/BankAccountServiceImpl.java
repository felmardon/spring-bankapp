package com.bankapp.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bankapp.domain.BankAccountDetails;
import com.bankapp.exception.NotEnoughBalanceException;
import com.bankapp.repository.BankAccountRepository;

/**
 * Business logic for bank accounts.
 *
 * <p>Consolidated from ch09 and ch10 {@code BankAccountServiceImpl}.
 * The balance-subtraction logic that lived in ch09's
 * {@code BankAccountRepositoryImpl} has been promoted here, since
 * it's a business rule, not data access.
 */
@Service
@Transactional
public class BankAccountServiceImpl implements BankAccountService {

    private static final Logger log = LoggerFactory.getLogger(BankAccountServiceImpl.class);

    private final BankAccountRepository bankAccountRepository;

    public BankAccountServiceImpl(BankAccountRepository bankAccountRepository) {
        this.bankAccountRepository = bankAccountRepository;
    }

    @Override
    public BankAccountDetails createBankAccount(BankAccountDetails bankAccountDetails) {
        log.info("Creating bank account with balance={}", bankAccountDetails.getBalanceAmount());
        bankAccountDetails.setLastTransactionTimestamp(LocalDateTime.now());
        return bankAccountRepository.save(bankAccountDetails);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<BankAccountDetails> findById(Long accountId) {
        return bankAccountRepository.findById(accountId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BankAccountDetails> findAll() {
        return bankAccountRepository.findAll();
    }

    @Override
    public void subtractFromAccount(Long accountId, int amount) {
        log.info("Subtracting {} from account {}", amount, accountId);
        BankAccountDetails account = bankAccountRepository.findById(accountId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Bank account not found: " + accountId));

        if (account.getBalanceAmount() < amount) {
            throw new NotEnoughBalanceException(accountId, amount, account.getBalanceAmount());
        }

        account.setBalanceAmount(account.getBalanceAmount() - amount);
        account.setLastTransactionTimestamp(LocalDateTime.now());
        bankAccountRepository.save(account);
    }
}

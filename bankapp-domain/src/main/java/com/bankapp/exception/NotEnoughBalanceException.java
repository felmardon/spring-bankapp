package com.bankapp.exception;

/**
 * Thrown when a bank account has insufficient funds for an operation
 * (e.g. opening a fixed deposit that exceeds the balance).
 *
 * <p>Originally from ch19-reactor3-webservice and
 * ch09-springdata-jpa (BankAccountRepositoryImpl).
 */
public class NotEnoughBalanceException extends RuntimeException {

    public NotEnoughBalanceException(String message) {
        super(message);
    }

    public NotEnoughBalanceException(Long accountId, int requested, int available) {
        super("Account " + accountId + ": requested " + requested
                + " but only " + available + " available");
    }
}

package com.bankapp.exception;

/**
 * Thrown when a requested fixed deposit does not exist.
 *
 * <p>Originally from ch09-springdata-jpa.
 */
public class NoFixedDepositFoundException extends RuntimeException {

    public NoFixedDepositFoundException(String message) {
        super(message);
    }

    public NoFixedDepositFoundException(Long fixedDepositId) {
        super("No fixed deposit found with id: " + fixedDepositId);
    }
}

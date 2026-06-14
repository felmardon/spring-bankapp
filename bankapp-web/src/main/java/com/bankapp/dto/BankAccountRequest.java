package com.bankapp.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * DTO for creating a bank account via the REST API.
 */
public record BankAccountRequest(

    @NotNull(message = "Initial balance is required")
    @Min(value = 0, message = "Balance cannot be negative")
    Integer initialBalance
) {}

package com.bankapp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO for creating or editing a fixed deposit via the REST API.
 *
 * <p>Decouples the API contract from the JPA entity. The original
 * ch14 used the domain object directly with String-typed fields;
 * this DTO uses proper types with validation annotations so that
 * {@code @Valid} on the controller method triggers Bean Validation
 * automatically — replacing the hand-rolled
 * {@code FixedDepositDetailsValidator} from ch14.
 */
public record FixedDepositRequest(

    @NotNull(message = "Account ID is required")
    Long accountId,

    @NotNull(message = "Amount is required")
    @Min(value = 1000, message = "Deposit amount must be at least 1000")
    @Max(value = 500000, message = "Deposit amount must not exceed 500,000")
    Integer amount,

    @NotNull(message = "Tenure is required")
    @Min(value = 6, message = "Tenure must be at least 6 months")
    Integer tenure,

    @NotBlank(message = "Email is required")
    @Email(message = "Must be a valid email address")
    @Size(min = 5, max = 100)
    String email
) {}

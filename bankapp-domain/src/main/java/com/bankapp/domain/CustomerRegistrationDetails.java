package com.bankapp.domain;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

/**
 * Captures the information submitted when a customer registers
 * for a new bank account.
 *
 * <p>Originally from ch04-bankapp-context-aware. Promoted to a
 * JPA entity so it can be persisted alongside the rest of the domain.
 */
@Entity
@Table(name = "customer_registrations")
public class CustomerRegistrationDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "registration_id")
    private Long registrationId;

    @NotBlank
    @Column(name = "account_number", nullable = false)
    private String accountNumber;

    @Column(name = "address")
    private String address;

    @Column(name = "card_number")
    private String cardNumber;

    // ──────────────────────────────────────────────
    //  Constructors
    // ──────────────────────────────────────────────

    public CustomerRegistrationDetails() {
    }

    public CustomerRegistrationDetails(String accountNumber, String address, String cardNumber) {
        this.accountNumber = accountNumber;
        this.address = address;
        this.cardNumber = cardNumber;
    }

    // ──────────────────────────────────────────────
    //  Accessors
    // ──────────────────────────────────────────────

    public Long getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(Long registrationId) {
        this.registrationId = registrationId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    // ──────────────────────────────────────────────
    //  equals / hashCode / toString
    // ──────────────────────────────────────────────

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CustomerRegistrationDetails that)) return false;
        return registrationId != null && registrationId.equals(that.registrationId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(registrationId);
    }

    @Override
    public String toString() {
        return "CustomerRegistrationDetails{" +
                "registrationId=" + registrationId +
                ", accountNumber='" + accountNumber + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}

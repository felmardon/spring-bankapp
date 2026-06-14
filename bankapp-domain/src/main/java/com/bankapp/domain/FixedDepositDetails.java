package com.bankapp.domain;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * A fixed-term deposit linked to a {@link BankAccountDetails bank account}.
 *
 * <p>Consolidated from multiple chapter implementations:
 * <ul>
 *   <li>ch9-springdata-jpa         — JPA entity, @ManyToOne relationship, column mappings</li>
 *   <li>ch6-jsr380-validation      — Bean Validation constraints on amount / tenure / email</li>
 *   <li>ch13-jsr380-validation     — maturityDate, expanded validation rules</li>
 *   <li>ch12-bankapp / ch14-webservice — email field for notification</li>
 * </ul>
 *
 * @see BankAccountDetails
 */
@Entity
@Table(name = "fixed_deposit_details")
public class FixedDepositDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "fixed_deposit_id")
    private Long fixedDepositId;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", referencedColumnName = "account_id", nullable = false)
    private BankAccountDetails bankAccount;

    @Column(name = "fd_creation_date")
    private LocalDate fdCreationDate;

    @Column(name = "maturity_date")
    private LocalDate maturityDate;

    @NotNull
    @Min(value = 1000, message = "Deposit amount must be at least 1000")
    @Max(value = 500000, message = "Deposit amount must not exceed 500,000")
    @Column(name = "amount", nullable = false)
    private int fdAmount;

    @NotNull
    @Min(value = 6, message = "Tenure must be at least 6 months")
    @Column(name = "tenure", nullable = false)
    private int tenure;

    @NotBlank(message = "Email must not be blank")
    @Email(message = "Must be a valid email address")
    @Size(min = 5, max = 100)
    @Column(name = "email", length = 100)
    private String email;

    @NotNull
    @Column(name = "active", nullable = false, length = 1)
    private String active = "Y";

    // ──────────────────────────────────────────────
    //  Constructors
    // ──────────────────────────────────────────────

    public FixedDepositDetails() {
    }

    public FixedDepositDetails(int fdAmount, int tenure, String email) {
        this.fdAmount = fdAmount;
        this.tenure = tenure;
        this.email = email;
    }

    // ──────────────────────────────────────────────
    //  Accessors
    // ──────────────────────────────────────────────

    public Long getFixedDepositId() {
        return fixedDepositId;
    }

    public void setFixedDepositId(Long fixedDepositId) {
        this.fixedDepositId = fixedDepositId;
    }

    public BankAccountDetails getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(BankAccountDetails bankAccount) {
        this.bankAccount = bankAccount;
    }

    public LocalDate getFdCreationDate() {
        return fdCreationDate;
    }

    public void setFdCreationDate(LocalDate fdCreationDate) {
        this.fdCreationDate = fdCreationDate;
    }

    public LocalDate getMaturityDate() {
        return maturityDate;
    }

    public void setMaturityDate(LocalDate maturityDate) {
        this.maturityDate = maturityDate;
    }

    public int getFdAmount() {
        return fdAmount;
    }

    public void setFdAmount(int fdAmount) {
        this.fdAmount = fdAmount;
    }

    public int getTenure() {
        return tenure;
    }

    public void setTenure(int tenure) {
        this.tenure = tenure;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getActive() {
        return active;
    }

    public void setActive(String active) {
        this.active = active;
    }

    // ──────────────────────────────────────────────
    //  Convenience
    // ──────────────────────────────────────────────

    public boolean isActive() {
        return "Y".equalsIgnoreCase(active);
    }

    // ──────────────────────────────────────────────
    //  equals / hashCode / toString
    // ──────────────────────────────────────────────

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FixedDepositDetails that)) return false;
        return fixedDepositId != null && fixedDepositId.equals(that.fixedDepositId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(fixedDepositId);
    }

    @Override
    public String toString() {
        return "FixedDepositDetails{" +
                "fixedDepositId=" + fixedDepositId +
                ", fdCreationDate=" + fdCreationDate +
                ", maturityDate=" + maturityDate +
                ", fdAmount=" + fdAmount +
                ", tenure=" + tenure +
                ", email='" + email + '\'' +
                ", active='" + active + '\'' +
                '}';
    }
}

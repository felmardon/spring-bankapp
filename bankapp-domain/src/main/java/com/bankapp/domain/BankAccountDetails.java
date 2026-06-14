package com.bankapp.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonManagedReference;

/**
 * A customer's bank account.
 *
 * <p>Consolidated from multiple chapter implementations:
 * <ul>
 *   <li>ch9-springdata-jpa  — JPA entity with column mappings</li>
 *   <li>ch9-springdata-mongo — embedded fixed-deposit list + helper methods</li>
 *   <li>ch8-bankapp-tx-jdbc  — balance-subtraction logic (moved to service/repository)</li>
 * </ul>
 *
 * @see FixedDepositDetails
 */
@Entity
@Table(name = "bank_account_details")
public class BankAccountDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "account_id")
    private Long accountId;

    @NotNull
    @Min(0)
    @Column(name = "balance_amount", nullable = false)
    private int balanceAmount;

    @Column(name = "last_transaction_ts")
    private LocalDateTime lastTransactionTimestamp;

    @JsonManagedReference
    @OneToMany(mappedBy = "bankAccount", cascade = CascadeType.ALL,
               orphanRemoval = true, fetch = FetchType.LAZY)
    private List<FixedDepositDetails> fixedDeposits = new ArrayList<>();

    // ──────────────────────────────────────────────
    //  Constructors
    // ──────────────────────────────────────────────

    public BankAccountDetails() {
    }

    public BankAccountDetails(int balanceAmount) {
        this.balanceAmount = balanceAmount;
    }

    // ──────────────────────────────────────────────
    //  Relationship helpers (from ch9-mongo pattern)
    // ──────────────────────────────────────────────

    /**
     * Adds a fixed deposit and sets the owning side of the relationship.
     */
    public void addFixedDeposit(FixedDepositDetails fixedDeposit) {
        fixedDeposits.add(fixedDeposit);
        fixedDeposit.setBankAccount(this);
    }

    /**
     * Removes a fixed deposit and clears the owning side.
     */
    public void removeFixedDeposit(FixedDepositDetails fixedDeposit) {
        fixedDeposits.remove(fixedDeposit);
        fixedDeposit.setBankAccount(null);
    }

    // ──────────────────────────────────────────────
    //  Accessors
    // ──────────────────────────────────────────────

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public int getBalanceAmount() {
        return balanceAmount;
    }

    public void setBalanceAmount(int balanceAmount) {
        this.balanceAmount = balanceAmount;
    }

    public LocalDateTime getLastTransactionTimestamp() {
        return lastTransactionTimestamp;
    }

    public void setLastTransactionTimestamp(LocalDateTime lastTransactionTimestamp) {
        this.lastTransactionTimestamp = lastTransactionTimestamp;
    }

    public List<FixedDepositDetails> getFixedDeposits() {
        return fixedDeposits;
    }

    public void setFixedDeposits(List<FixedDepositDetails> fixedDeposits) {
        this.fixedDeposits = fixedDeposits;
    }

    // ──────────────────────────────────────────────
    //  equals / hashCode / toString
    // ──────────────────────────────────────────────

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BankAccountDetails that)) return false;
        return accountId != null && accountId.equals(that.accountId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(accountId);
    }

    @Override
    public String toString() {
        return "BankAccountDetails{" +
                "accountId=" + accountId +
                ", balanceAmount=" + balanceAmount +
                ", lastTransactionTimestamp=" + lastTransactionTimestamp +
                ", fixedDepositCount=" + fixedDeposits.size() +
                '}';
    }
}

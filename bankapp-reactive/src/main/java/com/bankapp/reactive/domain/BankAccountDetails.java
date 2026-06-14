package com.bankapp.reactive.domain;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * MongoDB document for bank accounts.
 * From ch09-springdata-mongo / ch19-reactor3-webservice.
 *
 * Unlike the JPA version, fixed deposits are EMBEDDED documents
 * (MongoDB's nested-document pattern) instead of a separate
 * collection with foreign keys.
 */
@Document(collection = "bankaccounts")
public class BankAccountDetails {

    @Id
    private String accountId;
    private int balance;
    private Date lastTransactionTimestamp;
    private List<FixedDepositDetails> fixedDeposits = new ArrayList<>();

    public BankAccountDetails() {}

    public BankAccountDetails(int balance) {
        this.balance = balance;
        this.lastTransactionTimestamp = new Date();
    }

    public void addFixedDeposit(FixedDepositDetails fd) {
        fixedDeposits.add(fd);
    }

    // ── Accessors ──
    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }
    public int getBalance() { return balance; }
    public void setBalance(int balance) { this.balance = balance; }
    public Date getLastTransactionTimestamp() { return lastTransactionTimestamp; }
    public void setLastTransactionTimestamp(Date ts) { this.lastTransactionTimestamp = ts; }
    public List<FixedDepositDetails> getFixedDeposits() { return fixedDeposits; }
    public void setFixedDeposits(List<FixedDepositDetails> fds) { this.fixedDeposits = fds; }
}

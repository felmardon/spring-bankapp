package com.bankapp.reactive.domain;

import java.util.Date;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;

/**
 * Embedded document for fixed deposits within a BankAccountDetails.
 * From ch09-springdata-mongo / ch19-reactor3-webservice.
 */
public class FixedDepositDetails {

    @Id
    private ObjectId fixedDepositId;
    private Date fdCreationDate;
    private int fdAmount;
    private int tenure;
    private String active;

    public FixedDepositDetails() {
        this.fixedDepositId = ObjectId.get();
    }

    public FixedDepositDetails(int fdAmount, int tenure) {
        this();
        this.fdAmount = fdAmount;
        this.tenure = tenure;
        this.fdCreationDate = new Date();
        this.active = "Y";
    }

    // ── Accessors ──
    public ObjectId getFixedDepositId() { return fixedDepositId; }
    public void setFixedDepositId(ObjectId id) { this.fixedDepositId = id; }
    public Date getFdCreationDate() { return fdCreationDate; }
    public void setFdCreationDate(Date d) { this.fdCreationDate = d; }
    public int getFdAmount() { return fdAmount; }
    public void setFdAmount(int a) { this.fdAmount = a; }
    public int getTenure() { return tenure; }
    public void setTenure(int t) { this.tenure = t; }
    public String getActive() { return active; }
    public void setActive(String a) { this.active = a; }
}

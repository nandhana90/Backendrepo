package com.cts.regreportx.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "deposits")
public class Deposit {

    public Deposit() {
    }

    @Id
    @Column(name = "\"DepositID\"")
    private String depositId;

    @Column(name = "\"CustomerID\"")
    private Integer customerId;

    @Column(name = "\"BranchID\"")
    private String branchId;

    @Column(name = "\"DepositType\"")
    private String depositType;

    @Column(name = "\"Amount\"")
    private BigDecimal amount;

    @Column(name = "\"InterestRate\"")
    private BigDecimal interestRate;

    @Column(name = "\"Currency\"")
    private String currency;

    @Column(name = "\"OpenDate\"")
    private LocalDate openDate;

    @Column(name = "\"MaturityDate\"")
    private LocalDate maturityDate;

    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @JoinColumn(name = "BatchID")
    @JsonIgnore
    private RawDataBatch rawDataBatch;

    public String getDepositId() {
        return depositId;
    }

    public void setDepositId(String depositId) {
        this.depositId = depositId;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public String getDepositType() {
        return depositType;
    }

    public void setDepositType(String depositType) {
        this.depositType = depositType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public LocalDate getOpenDate() {
        return openDate;
    }

    public void setOpenDate(LocalDate openDate) {
        this.openDate = openDate;
    }

    public LocalDate getMaturityDate() {
        return maturityDate;
    }

    public void setMaturityDate(LocalDate maturityDate) {
        this.maturityDate = maturityDate;
    }

    public RawDataBatch getRawDataBatch() {
        return rawDataBatch;
    }

    public void setRawDataBatch(RawDataBatch rawDataBatch) {
        this.rawDataBatch = rawDataBatch;
    }
}


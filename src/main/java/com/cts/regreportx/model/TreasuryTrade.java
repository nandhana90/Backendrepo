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
@Table(name = "treasury")
public class TreasuryTrade {

    public TreasuryTrade() {
    }

    @Id
    @Column(name = "\"TradeID\"")
    private String tradeId;

    @Column(name = "\"Instrument\"")
    private String instrument;

    @Column(name = "\"Counterparty\"")
    private String counterparty;

    @Column(name = "\"Notional\"")
    private BigDecimal notional;

    @Column(name = "\"Currency\"")
    private String currency;

    @Column(name = "\"TradeDate\"")
    private LocalDate tradeDate;

    @Column(name = "\"MaturityDate\"")
    private LocalDate maturityDate;

    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @JoinColumn(name = "BatchID")
    @JsonIgnore
    private RawDataBatch rawDataBatch;

    public String getTradeId() {
        return tradeId;
    }

    public void setTradeId(String tradeId) {
        this.tradeId = tradeId;
    }

    public String getInstrument() {
        return instrument;
    }

    public void setInstrument(String instrument) {
        this.instrument = instrument;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public BigDecimal getNotional() {
        return notional;
    }

    public void setNotional(BigDecimal notional) {
        this.notional = notional;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public LocalDate getTradeDate() {
        return tradeDate;
    }

    public void setTradeDate(LocalDate tradeDate) {
        this.tradeDate = tradeDate;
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


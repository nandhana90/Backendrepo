package com.cts.regreportx.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "RawRecord")
public class RawRecord {

    public RawRecord() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RawRecordID")
    private Integer rawRecordId;

    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @JoinColumn(name = "BatchID")
    private RawDataBatch batch;

    @Column(name = "PayloadJSON", columnDefinition = "TEXT")
    private String payloadJson;

    @Column(name = "RecordDate")
    private LocalDateTime recordDate;

    public Integer getRawRecordId() {
        return rawRecordId;
    }

    public void setRawRecordId(Integer rawRecordId) {
        this.rawRecordId = rawRecordId;
    }

    public RawDataBatch getBatch() {
        return batch;
    }

    public void setBatch(RawDataBatch batch) {
        this.batch = batch;
    }

    public String getPayloadJson() {
        return payloadJson;
    }

    public void setPayloadJson(String payloadJson) {
        this.payloadJson = payloadJson;
    }

    public LocalDateTime getRecordDate() {
        return recordDate;
    }

    public void setRecordDate(LocalDateTime recordDate) {
        this.recordDate = recordDate;
    }
}


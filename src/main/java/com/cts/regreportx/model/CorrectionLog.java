package com.cts.regreportx.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "CorrectionLog")
public class CorrectionLog {

    public CorrectionLog() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CorrectionID")
    private Integer correctionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ExceptionID")
    private ExceptionRecord exceptionRecord;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DataQualityIssueID")
    private DataQualityIssue dataQualityIssue;

    @Column(name = "OldValue")
    private String oldValue;

    @Column(name = "NewValue")
    private String newValue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CorrectedBy")
    private User correctedByUser;

    @Column(name = "CorrectedDate")
    private LocalDateTime correctedDate;

    public Integer getCorrectionId() {
        return correctionId;
    }

    public void setCorrectionId(Integer correctionId) {
        this.correctionId = correctionId;
    }

    public ExceptionRecord getExceptionRecord() {
        return exceptionRecord;
    }

    public void setExceptionRecord(ExceptionRecord exceptionRecord) {
        this.exceptionRecord = exceptionRecord;
    }

    public DataQualityIssue getDataQualityIssue() {
        return dataQualityIssue;
    }

    public void setDataQualityIssue(DataQualityIssue dataQualityIssue) {
        this.dataQualityIssue = dataQualityIssue;
    }

    public String getOldValue() {
        return oldValue;
    }

    public void setOldValue(String oldValue) {
        this.oldValue = oldValue;
    }

    public String getNewValue() {
        return newValue;
    }

    public void setNewValue(String newValue) {
        this.newValue = newValue;
    }

    public User getCorrectedByUser() {
        return correctedByUser;
    }

    public void setCorrectedByUser(User correctedByUser) {
        this.correctedByUser = correctedByUser;
    }

    public LocalDateTime getCorrectedDate() {
        return correctedDate;
    }

    public void setCorrectedDate(LocalDateTime correctedDate) {
        this.correctedDate = correctedDate;
    }
}


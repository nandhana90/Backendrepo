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
@Table(name = "DataQualityIssue")
public class DataQualityIssue {

    public DataQualityIssue() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IssueID")
    private Integer issueId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "BatchID")
    private RawDataBatch batch;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RuleID")
    private ValidationRule rule;

    @Column(name = "RecordID")
    private String recordId;

    @Column(name = "Message")
    private String message;

    @Column(name = "Severity")
    private String severity;

    @Column(name = "LoggedDate")
    private LocalDateTime loggedDate;

    @Column(name = "Status")
    private String status;

    public Integer getIssueId() {
        return issueId;
    }

    public void setIssueId(Integer issueId) {
        this.issueId = issueId;
    }

    public RawDataBatch getBatch() {
        return batch;
    }

    public void setBatch(RawDataBatch batch) {
        this.batch = batch;
    }

    public ValidationRule getRule() {
        return rule;
    }

    public void setRule(ValidationRule rule) {
        this.rule = rule;
    }

    public String getRecordId() {
        return recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public LocalDateTime getLoggedDate() {
        return loggedDate;
    }

    public void setLoggedDate(LocalDateTime loggedDate) {
        this.loggedDate = loggedDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}


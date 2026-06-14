package com.bankapp.domain;

import java.time.LocalDateTime;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

/**
 * A customer service request (e.g. complaint, inquiry, change request).
 *
 * <p>Originally from ch04-bankapp-context-aware. Promoted to a
 * JPA entity for persistence.
 */
@Entity
@Table(name = "customer_requests")
public class CustomerRequestDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "request_id")
    private Long requestId;

    @NotBlank
    @Column(name = "type", nullable = false)
    private String type;

    @Column(name = "description", length = 1000)
    private String description;

    @Column(name = "category")
    private String category;

    @Column(name = "assigned_department")
    private String assignedDepartment;

    @Column(name = "submission_date")
    private LocalDateTime submissionDate;

    @Column(name = "status")
    private String status;

    @Column(name = "resolution_time_days")
    private Integer resolutionTimeInDays;

    // ──────────────────────────────────────────────
    //  Constructors
    // ──────────────────────────────────────────────

    public CustomerRequestDetails() {
    }

    public CustomerRequestDetails(String type, String description, String category) {
        this.type = type;
        this.description = description;
        this.category = category;
    }

    // ──────────────────────────────────────────────
    //  Accessors
    // ──────────────────────────────────────────────

    public Long getRequestId() {
        return requestId;
    }

    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getAssignedDepartment() {
        return assignedDepartment;
    }

    public void setAssignedDepartment(String assignedDepartment) {
        this.assignedDepartment = assignedDepartment;
    }

    public LocalDateTime getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(LocalDateTime submissionDate) {
        this.submissionDate = submissionDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getResolutionTimeInDays() {
        return resolutionTimeInDays;
    }

    public void setResolutionTimeInDays(Integer resolutionTimeInDays) {
        this.resolutionTimeInDays = resolutionTimeInDays;
    }

    // ──────────────────────────────────────────────
    //  equals / hashCode / toString
    // ──────────────────────────────────────────────

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CustomerRequestDetails that)) return false;
        return requestId != null && requestId.equals(that.requestId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(requestId);
    }

    @Override
    public String toString() {
        return "CustomerRequestDetails{" +
                "requestId=" + requestId +
                ", type='" + type + '\'' +
                ", category='" + category + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

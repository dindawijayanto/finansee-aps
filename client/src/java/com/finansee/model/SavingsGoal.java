package com.finansee.model;

import com.fasterxml.jackson.annotation.JsonSetter;
import java.math.BigDecimal;
import java.util.Date;

public class SavingsGoal {
    private String id;
    private String title;
    private Double targetAmount;
    private Double savedAmount; // Nama field di Backend DTO sekarang 'savedAmount'
    private Date deadline;
    private String status;
    private Double progressPercentage; // Baru: Backend mengirim hitungan persen

    public SavingsGoal() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Double getTargetAmount() { return targetAmount; }

    @JsonSetter("targetAmount")
    public void setTargetAmount(BigDecimal targetAmount) {
        this.targetAmount = targetAmount != null ? targetAmount.doubleValue() : 0.0;
    }
    public void setTargetAmount(Double targetAmount) { this.targetAmount = targetAmount; }

    public Double getSavedAmount() { return savedAmount; }

    @JsonSetter("savedAmount")
    public void setSavedAmount(BigDecimal savedAmount) {
        this.savedAmount = savedAmount != null ? savedAmount.doubleValue() : 0.0;
    }
    public void setSavedAmount(Double savedAmount) { this.savedAmount = savedAmount; }

    // Alias agar kode UI lama (getCurrentAmount) tidak error
    public Double getCurrentAmount() { return savedAmount; }

    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getProgressPercentage() { return progressPercentage; }
    public void setProgressPercentage(Double progressPercentage) { this.progressPercentage = progressPercentage; }
}
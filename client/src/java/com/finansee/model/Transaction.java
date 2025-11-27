package com.finansee.model;

import java.time.LocalDateTime;

public class Transaction {
    private String id;
    private String title;
    private Double amount;
    private String type;     // INCOME / EXPENSE
    private String category;
    private LocalDateTime createdAt;

    public Transaction() {}

    public Transaction(String title, Double amount, String type) {
        this.title = title;
        this.amount = amount;
        this.type = type;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
package com.finansee.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // Tambahkan ini
import com.fasterxml.jackson.annotation.JsonSetter;
import java.math.BigDecimal;
import java.util.Date;

// Tambahkan ignoreUnknown agar field tak dikenal tidak bikin crash
@JsonIgnoreProperties(ignoreUnknown = true)
public class Transaction {
    private String id;
    private String title;
    private Double amount;
    private String type;
    private String note;

    // PERBAIKAN DI SINI:
    // Hapus 'pattern = ...'
    // Cukup gunakan shape STRING, Jackson akan otomatis mengenali format ISO (+00:00)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Date date;

    private String categoryName;
    private String categoryIconUrl;

    public Transaction() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Double getAmount() { return amount; }

    @JsonSetter("amount")
    public void setAmount(BigDecimal amount) {
        this.amount = amount != null ? amount.doubleValue() : 0.0;
    }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public String getCategoryIconUrl() { return categoryIconUrl; }
    public void setCategoryIconUrl(String categoryIconUrl) { this.categoryIconUrl = categoryIconUrl; }
}
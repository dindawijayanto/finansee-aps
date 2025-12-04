package com.finansee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // Import Ini
import com.fasterxml.jackson.annotation.JsonSetter;
import java.math.BigDecimal;
import java.time.LocalDate;

// Tambahkan Anotasi ini agar field 'netFlow' dari backend tidak bikin error
@JsonIgnoreProperties(ignoreUnknown = true)
public class PeriodSummary {
    private LocalDate startDate;
    private Double income;
    private Double expense;

    // --- Getters ---
    public LocalDate getStartDate() { return startDate; }
    public Double getIncome() { return income; }
    public Double getExpense() { return expense; }

    // --- Setters ---
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getDate() { return startDate; }

    @JsonSetter("income")
    public void setIncome(BigDecimal income) {
        this.income = income != null ? income.doubleValue() : 0.0;
    }

    @JsonSetter("expense")
    public void setExpense(BigDecimal expense) {
        this.expense = expense != null ? expense.doubleValue() : 0.0;
    }
}
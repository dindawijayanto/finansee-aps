package com.finansee.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonSetter;

public class DailySummary {
    private LocalDate date;
    private Double income;
    private Double expense;

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Double getIncome() { return income; }
    public Double getExpense() { return expense; }

    @JsonSetter("income") // Anotasi WAJIB untuk menunjukkan setter yang digunakan
    public void setIncome(BigDecimal income) {
        this.income = income != null ? income.doubleValue() : 0.0;
    }

    @JsonSetter("expense") // Anotasi WAJIB
    public void setExpense(BigDecimal expense) {
        this.expense = expense != null ? expense.doubleValue() : 0.0;
    }
}
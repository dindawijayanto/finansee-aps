package com.finansee.model;

import com.fasterxml.jackson.annotation.JsonSetter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class DashboardData {
    private String userName;
    private Double totalBalance;
    private Double totalIncome;
    private Double totalExpense;
    private Double freeToSpendBalance;
    private Double goalsHeldAmount;

    private List<Transaction> recentTransactions = new ArrayList<>();
    private List<SavingsGoal> goals = new ArrayList<>();
    private List<Article> articles = new ArrayList<>();

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public Double getTotalBalance() { return totalBalance; }
    @JsonSetter("totalBalance")
    public void setTotalBalance(BigDecimal totalBalance) {
        this.totalBalance = totalBalance != null ? totalBalance.doubleValue() : 0.0;
    }

    public Double getTotalIncome() { return totalIncome; }
    @JsonSetter("totalIncome")
    public void setTotalIncome(BigDecimal totalIncome) {
        this.totalIncome = totalIncome != null ? totalIncome.doubleValue() : 0.0;
    }

    public Double getTotalExpense() { return totalExpense; }
    @JsonSetter("totalExpense")
    public void setTotalExpense(BigDecimal totalExpense) {
        this.totalExpense = totalExpense != null ? totalExpense.doubleValue() : 0.0;
    }

    public Double getFreeToSpendBalance() { return freeToSpendBalance; }
    @JsonSetter("freeToSpendBalance")
    public void setFreeToSpendBalance(BigDecimal val) {
        this.freeToSpendBalance = val != null ? val.doubleValue() : 0.0;
    }

    public Double getGoalsHeldAmount() { return goalsHeldAmount; }
    @JsonSetter("goalsHeldAmount")
    public void setGoalsHeldAmount(BigDecimal val) {
        this.goalsHeldAmount = val != null ? val.doubleValue() : 0.0;
    }

    public List<Transaction> getRecentTransactions() { return recentTransactions; }
    public void setRecentTransactions(List<Transaction> recentTransactions) { this.recentTransactions = recentTransactions; }

    public List<SavingsGoal> getGoals() { return goals; }
    public void setGoals(List<SavingsGoal> goals) { this.goals = goals; }

    public List<Article> getArticles() { return articles; }
    public void setArticles(List<Article> articles) { this.articles = articles; }

    // Setter manual overload untuk Double (fallback)
    public void setTotalBalance(Double d) { this.totalBalance = d; }
    public void setTotalIncome(Double d) { this.totalIncome = d; }
    public void setTotalExpense(Double d) { this.totalExpense = d; }
}
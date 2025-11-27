package com.finansee.model;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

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
    public void setTotalBalance(Double totalBalance) { this.totalBalance = totalBalance; }

    public Double getTotalIncome() { return totalIncome; }
    public void setTotalIncome(Double totalIncome) { this.totalIncome = totalIncome; }

    public Double getTotalExpense() { return totalExpense; }
    public void setTotalExpense(Double totalExpense) { this.totalExpense = totalExpense; }

    public List<Transaction> getRecentTransactions() { return recentTransactions; }
    public void setRecentTransactions(List<Transaction> recentTransactions) { this.recentTransactions = recentTransactions; }

    public List<SavingsGoal> getGoals() { return goals; }
    public void setGoals(List<SavingsGoal> goals) { this.goals = goals; }

    public List<Article> getArticles() { return articles; }
    public void setArticles(List<Article> articles) { this.articles = articles; }

    public Double getFreeToSpendBalance() { return freeToSpendBalance; }
    public void setFreeToSpendBalance(Double freeToSpendBalance) { this.freeToSpendBalance = freeToSpendBalance; }

    public Double getGoalsHeldAmount() { return goalsHeldAmount; }
    public void setGoalsHeldAmount(Double goalsHeldAmount) { this.goalsHeldAmount = goalsHeldAmount; }
}
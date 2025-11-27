package com.finansee.dto;

import com.finansee.entity.SavingGoal;
import lombok.Data;
import com.finansee.entity.Article;
import com.finansee.entity.Transaction;
import java.math.BigDecimal;
import java.util.List;

@Data
public class DashboardResponse {
    private String userName;
    private BigDecimal totalBalance;
    private BigDecimal totalIncome;
    private BigDecimal totalExpense;
    private BigDecimal freeToSpendBalance;
    private BigDecimal goalsHeldAmount;

    private List<SavingGoal> goals;
    private List<Transaction> recentTransactions;
    private List<Article> articles;
}
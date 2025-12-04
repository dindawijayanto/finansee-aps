package com.finansee.dto;

import lombok.Data;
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

    // WAJIB PAKAI DTO (Jangan Entity!)
    private List<SavingGoalDTO> goals;
    private List<TransactionResponseDTO> recentTransactions;
    private List<ArticleDTO> articles;
}
package com.finansee.service;

import com.finansee.dto.*;
import com.finansee.entity.*;
import com.finansee.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    @Autowired private AccountRepository accountRepo;
    @Autowired private TransactionRepository transactionRepo;
    @Autowired private SavingsGoalRepository goalRepo;
    @Autowired private ArticleRepository articleRepo;

    public DashboardResponse getDashboardData(UUID accountId) {
        DashboardResponse response = new DashboardResponse();

        // 1. Validasi Akun
        Account account = accountRepo.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        response.setUserName(account.getUser().getName());

        // FIX NPE: Cek jika balance null, set ke 0
        BigDecimal currentBalance = account.getBalance() != null ? account.getBalance() : BigDecimal.ZERO;
        response.setTotalBalance(currentBalance);

        // 2. Hitung Income & Expense (HANDLE NULL DARI QUERY)
        BigDecimal totalIncome = transactionRepo.sumTotalIncomeByAccount(accountId);
        BigDecimal totalExpense = transactionRepo.sumTotalExpenseByAccount(accountId);

        // Jika null (belum ada transaksi), ubah jadi ZERO
        response.setTotalIncome(totalIncome != null ? totalIncome : BigDecimal.ZERO);
        response.setTotalExpense(totalExpense != null ? totalExpense : BigDecimal.ZERO);

        // 3. Goals Logic
        List<SavingGoal> goalEntities = goalRepo.findByAccountId(accountId);

        BigDecimal totalSavedInGoals = goalEntities.stream()
                .map(g -> g.getSavedAmount() != null ? g.getSavedAmount() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        response.setGoalsHeldAmount(totalSavedInGoals);

        // Free To Spend = Saldo - Tabungan
        response.setFreeToSpendBalance(currentBalance.subtract(totalSavedInGoals));

        // --- MAPPING ENTITY KE DTO (FIX ERROR 500 JSON LOOP) ---

        // A. Map Goals
        List<SavingGoalDTO> goalDTOs = goalEntities.stream().map(g -> {
            SavingGoalDTO dto = new SavingGoalDTO();
            dto.setId(g.getId());
            dto.setTitle(g.getTitle());
            dto.setTargetAmount(g.getTargetAmount());
            dto.setSavedAmount(g.getSavedAmount());
            dto.setDeadline(g.getDeadline());
            // Hitung progress aman (hindari bagi 0)
            if (g.getTargetAmount() != null && g.getTargetAmount().compareTo(BigDecimal.ZERO) > 0) {
                double saved = g.getSavedAmount() != null ? g.getSavedAmount().doubleValue() : 0.0;
                dto.setProgressPercentage((saved / g.getTargetAmount().doubleValue()) * 100);
            }
            return dto;
        }).collect(Collectors.toList());
        response.setGoals(goalDTOs);

        // B. Map Recent Transactions
        List<Transaction> recentTx = transactionRepo.findTop5ByAccountIdOrderByDateDesc(accountId);
        // Jika null (kosong), inisialisasi list kosong
        if (recentTx == null) recentTx = Collections.emptyList();

        List<TransactionResponseDTO> txDTOs = recentTx.stream().map(this::mapToTxDTO).collect(Collectors.toList());
        response.setRecentTransactions(txDTOs);

        // C. Map Articles (Global)
        List<Article> articles = articleRepo.findAll();
        List<ArticleDTO> articleDTOs = articles.stream().map(a -> {
            ArticleDTO dto = new ArticleDTO();
            dto.setTitle(a.getTitle());
            dto.setContent(a.getContent());
            return dto;
        }).collect(Collectors.toList());
        response.setArticles(articleDTOs);

        return response;
    }

    // Helper untuk konversi Transaksi
    private TransactionResponseDTO mapToTxDTO(Transaction t) {
        TransactionResponseDTO dto = new TransactionResponseDTO();
        dto.setId(t.getId());
        dto.setTitle(t.getTitle());
        dto.setAmount(t.getAmount());
        dto.setType(t.getType());
        dto.setDate(t.getDate());
        dto.setNote(t.getNote());

        if (t.getCategory() != null) {
            dto.setCategoryName(t.getCategory().getName());
            dto.setCategoryIconUrl(t.getCategory().getIcon());
        } else {
            dto.setCategoryName("Uncategorized");
        }
        return dto;
    }
}
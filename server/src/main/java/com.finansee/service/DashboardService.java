package com.finansee.service;

import com.finansee.dto.DashboardResponse;
import com.finansee.repository.ArticleRepository;
import com.finansee.repository.SavingsGoalRepository;
import com.finansee.repository.TransactionRepository;
import com.finansee.repository.UserRepository;
import com.finansee.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class DashboardService {

    @Autowired private UserRepository userRepo;
    @Autowired private TransactionRepository transactionRepo;
    @Autowired private SavingsGoalRepository goalRepo;
    @Autowired private ArticleRepository articleRepo;

    public DashboardResponse getDashboardData() {
        DashboardResponse response = new DashboardResponse();

        // Mock single user logic
        User user = userRepo.findAll().stream().findFirst().orElse(null);
        BigDecimal totalIncome = transactionRepo.sumTotalIncome();
        BigDecimal totalExpense = transactionRepo.sumTotalExpense();

        if (user != null) {
            response.setUserName(user.getName());
            BigDecimal netWorth = totalIncome.subtract(totalExpense);
            BigDecimal goalsHeld = user.getGoalsHeldAmount();
            BigDecimal freeToSpend = netWorth.subtract(goalsHeld);
            response.setFreeToSpendBalance(freeToSpend);
            response.setGoalsHeldAmount(goalsHeld);
            response.setTotalBalance(user.getBalance());
        }

        BigDecimal income = transactionRepo.sumTotalIncome();
        BigDecimal expense = transactionRepo.sumTotalExpense();

        response.setTotalIncome(income != null ? income : BigDecimal.ZERO);
        response.setTotalExpense(expense != null ? expense : BigDecimal.ZERO);

        response.setGoals(goalRepo.findAll());
        response.setRecentTransactions(transactionRepo.findTop5ByOrderByCreatedAtDesc());
        response.setArticles(articleRepo.findAll());

        return response;
    }
}
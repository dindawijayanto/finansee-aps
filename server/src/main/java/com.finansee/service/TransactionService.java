package com.finansee.service;

import com.finansee.dto.ContributionRequestDTO;
import com.finansee.dto.TransactionRequestDTO;
import com.finansee.entity.Category;
import com.finansee.entity.SavingGoal;
import com.finansee.entity.Transaction;
import com.finansee.entity.User;
import com.finansee.entity.SavingGoal;
import com.finansee.dto.ContributionRequestDTO;
import com.finansee.repository.CategoryRepository;
import com.finansee.repository.SavingsGoalRepository;
import com.finansee.repository.TransactionRepository;
import com.finansee.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionService {
    @Autowired private SavingsGoalRepository goalRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private TransactionRepository transactionRepository;
    @Autowired private CategoryRepository categoryRepository;

    public List<Transaction> findAllTransactions() {
        return transactionRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    @Transactional
    public Transaction createTransaction(TransactionRequestDTO dto) {
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));

        Transaction transaction = convertToEntity(dto, category);
        transaction = transactionRepository.save(transaction);

        // Update Saldo User (Asumsi single user)
        updateUserBalance(transaction.getAmount(), transaction.getType());

        return transaction;
    }

    // Logic update saldo di database
    private void updateUserBalance(BigDecimal amount, String type) {
        User user = userRepository.findAll().stream().findFirst()
                .orElseThrow(() -> new RuntimeException("User not found"));

        BigDecimal newBalance = user.getBalance();

        if ("INCOME".equalsIgnoreCase(type)) {
            newBalance = newBalance.add(amount);
        } else if ("EXPENSE".equalsIgnoreCase(type)) {
            newBalance = newBalance.subtract(amount);
        }

        user.setBalance(newBalance);
        userRepository.save(user);
    }

    @Transactional
    public void contributeToGoal(ContributionRequestDTO dto) {
        SavingGoal goal = goalRepository.findById(dto.getGoalId())
                .orElseThrow(() -> new IllegalArgumentException("Target Goal tidak ditemukan."));

        User user = userRepository.findAll().stream().findFirst()
                .orElseThrow(() -> new RuntimeException("User tidak ditemukan."));

        // Kurangi Goals Held Amount di User
        user.setGoalsHeldAmount(user.getGoalsHeldAmount().add(dto.getAmount()));
        userRepository.save(user); // Simpan perubahan dana hold

        // 2. UPDATE GOAL AMOUNT
        goal.setCurrentAmount(goal.getCurrentAmount().add(dto.getAmount()));
        goalRepository.save(goal);
    }

    private Transaction convertToEntity(TransactionRequestDTO dto, Category category) {
        Transaction entity = new Transaction();
        entity.setTitle(dto.getTitle());
        entity.setAmount(dto.getAmount());
        entity.setType(dto.getType());
        entity.setCategory(category.getName());
        entity.setCreatedAt(dto.getDateTime());
        return entity;
    }
}

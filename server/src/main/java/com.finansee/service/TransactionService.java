package com.finansee.service;

import com.finansee.dto.ContributionRequestDTO;
import com.finansee.dto.TransactionRequestDTO;
import com.finansee.entity.*;
import com.finansee.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class TransactionService {

    @Autowired private TransactionRepository transactionRepository;
    @Autowired private AccountRepository accountRepository;
    @Autowired private CategoryRepository categoryRepository;
    @Autowired private SavingsGoalRepository goalRepository;

    public List<Transaction> findTransactionsByAccount(UUID accountId) {
        return transactionRepository.findByAccountIdOrderByDateDesc(accountId);
    }

    @Transactional
    public Transaction createTransaction(UUID accountId, TransactionRequestDTO dto) {
        // 1. Ambil Akun
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found with ID: " + accountId));

        // 2. Ambil Kategori (Opsional, handle null)
        Category category = null;
        if (dto.getCategoryId() != null) {
            category = categoryRepository.findById(dto.getCategoryId())
                    .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        }

        // 3. Konversi DTO ke Entity
        Transaction transaction = new Transaction();
        transaction.setAccount(account); // Bind ke Account
        transaction.setTitle(dto.getTitle());
        transaction.setAmount(dto.getAmount());
        transaction.setType(dto.getType());
        transaction.setCategory(category);
        transaction.setNote(dto.getNote());

        // Konversi LocalDateTime ke Date (Legacy Date)
        if (dto.getDateTime() != null) {
            transaction.setDate(Date.from(dto.getDateTime().atZone(ZoneId.systemDefault()).toInstant()));
        } else {
            transaction.setDate(new Date());
        }

        // 4. Simpan Transaksi
        transaction = transactionRepository.save(transaction);

        // 5. Update Saldo Akun
        updateAccountBalance(account, dto.getAmount(), dto.getType());

        return transaction;
    }

    private void updateAccountBalance(Account account, BigDecimal amount, String type) {
        if ("INCOME".equalsIgnoreCase(type)) {
            account.setBalance(account.getBalance().add(amount));
        } else if ("EXPENSE".equalsIgnoreCase(type)) {
            account.setBalance(account.getBalance().subtract(amount));
        }
        accountRepository.save(account);
    }

    @Transactional
    public void contributeToGoal(UUID accountId, ContributionRequestDTO dto) {
        // 1. Validasi Goal
        SavingGoal goal = goalRepository.findById(dto.getGoalId())
                .orElseThrow(() -> new IllegalArgumentException("Goal not found"));

        // 2. Validasi Akun
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        // 3. Cek Saldo Cukup
        if (account.getBalance().compareTo(dto.getAmount()) < 0) {
            throw new RuntimeException("Saldo tidak mencukupi untuk kontribusi goal.");
        }

        // 4. Tambah Saved Amount di Goal
        goal.setSavedAmount(goal.getSavedAmount().add(dto.getAmount()));
        goalRepository.save(goal);

        // 5. Kurangi Saldo di Akun (Uang dipindah ke Goal)
        account.setBalance(account.getBalance().subtract(dto.getAmount()));
        accountRepository.save(account);

        // Opsional: Catat ini sebagai Transaksi Expense agar muncul di history
        // createTransaction(...) logic here if needed
    }
}
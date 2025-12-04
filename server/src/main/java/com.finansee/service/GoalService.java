package com.finansee.service;

import com.finansee.dto.GoalRequestDTO;
import com.finansee.entity.Account;
import com.finansee.entity.SavingGoal;
import com.finansee.repository.AccountRepository;
import com.finansee.repository.SavingsGoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
public class GoalService {
    @Autowired private SavingsGoalRepository goalRepository;
    @Autowired private AccountRepository accountRepository;

    public SavingGoal createGoal(UUID accountId, GoalRequestDTO dto) {
        // 1. Validasi Akun
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        // 2. Buat Entity
        SavingGoal goal = convertToEntity(dto);
        goal.setAccount(account); // Set Owner Goal

        return goalRepository.save(goal);
    }

    private SavingGoal convertToEntity(GoalRequestDTO dto) {
        SavingGoal entity = new SavingGoal();
        entity.setTitle(dto.getTitle());
        entity.setTargetAmount(dto.getTargetAmount());

        // Jika user input savedAmount awal, pakai itu. Jika null, set 0.
        entity.setSavedAmount(dto.getSavedAmount() != null ? dto.getSavedAmount() : java.math.BigDecimal.ZERO);

        entity.setCreatedAt(new Date());

        // Deadline direct assignment karena tipe data DTO dan Entity sudah sama-sama Date (berdasarkan update terakhir)
        entity.setDeadline(dto.getDeadline());

        return entity;
    }
}
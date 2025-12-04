package com.finansee.repository;

import com.finansee.entity.SavingGoal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface SavingsGoalRepository extends JpaRepository<SavingGoal, UUID> {
    // Menampilkan goals milik akun tertentu
    List<SavingGoal> findByAccountId(UUID accountId);
}
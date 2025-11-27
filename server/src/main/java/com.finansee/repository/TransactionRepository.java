package com.finansee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.finansee.entity.Transaction;
import java.math.BigDecimal;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, String> {
    List<Transaction> findTop5ByOrderByCreatedAtDesc();

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.type = 'INCOME'")
    BigDecimal sumTotalIncome();

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.type = 'EXPENSE'")
    BigDecimal sumTotalExpense();

    @Query(value =
            "SELECT " +
                    "CAST(t.created_at AS DATE) AS transaction_date, " +
                    "SUM(CASE WHEN t.type = 'INCOME' THEN t.amount ELSE 0 END) AS total_income, " +
                    "SUM(CASE WHEN t.type = 'EXPENSE' THEN t.amount ELSE 0 END) AS total_expense " +
                    "FROM transactions t " +
                    "GROUP BY CAST(t.created_at AS DATE) " +
                    "ORDER BY transaction_date ASC", nativeQuery = true)
    List<Object[]> findDailySummaryData();
}
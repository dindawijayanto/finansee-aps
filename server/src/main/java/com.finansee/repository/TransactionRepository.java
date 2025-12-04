package com.finansee.repository;

import com.finansee.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    // Ambil 5 transaksi terakhir berdasarkan Account ID
    List<Transaction> findTop5ByAccountIdOrderByDateDesc(UUID accountId);

    // Ambil semua transaksi berdasarkan Account ID
    List<Transaction> findByAccountIdOrderByDateDesc(UUID accountId);

    // Sum Income per Account
    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.type = 'INCOME' AND t.account.id = :accountId")
    BigDecimal sumTotalIncomeByAccount(@Param("accountId") UUID accountId);

    // Sum Expense per Account
    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.type = 'EXPENSE' AND t.account.id = :accountId")
    BigDecimal sumTotalExpenseByAccount(@Param("accountId") UUID accountId);

    // Native Query untuk grafik harian (Updated kolom created_at -> date)
    // Dan ditambahkan WHERE account_id
    @Query(value =
            "SELECT " +
                    "CAST(t.date AS DATE) AS transaction_date, " +
                    "SUM(CASE WHEN t.type = 'INCOME' THEN t.amount ELSE 0 END) AS total_income, " +
                    "SUM(CASE WHEN t.type = 'EXPENSE' THEN t.amount ELSE 0 END) AS total_expense " +
                    "FROM transactions t " +
                    "WHERE t.account_id = :accountId " +
                    "GROUP BY CAST(t.date AS DATE) " +
                    "ORDER BY transaction_date ASC", nativeQuery = true)
    List<Object[]> findDailySummaryDataByAccount(@Param("accountId") UUID accountId);
}
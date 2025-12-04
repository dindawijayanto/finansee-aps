package com.finansee.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // Relasi ke Account (Bukan User)
    @ManyToOne
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    private BigDecimal amount;

    // Relasi Category (Optional: bisa pakai ID atau Entity, di sini pakai Entity lebih rapi)
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @Temporal(TemporalType.TIMESTAMP)
    private Date date;

    private String title;
    private String note;
    private String type; // INCOME / EXPENSE/ Savings_Deposit / Savings_Withdraw

    // Jika transaksi ini untuk tabungan
    @ManyToOne
    @JoinColumn(name = "savings_goal_id", nullable = true)
    private SavingGoal savingsGoal;
}
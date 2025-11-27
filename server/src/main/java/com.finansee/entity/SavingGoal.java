package com.finansee.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@Table(name = "savings_goal") // Pastikan nama tabel benar
public class SavingGoal {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // Menggunakan Generator UUID standar JPA
    private UUID id; // Tipe data harus UUID (sesuai perbaikan)

    private String title;
    private BigDecimal targetAmount;
    private BigDecimal currentAmount;

    @Temporal(TemporalType.TIMESTAMP)
    private LocalDateTime deadline; // Tipe data harus LocalDateTime (sesuai perbaikan)

    private String status;
    private String colorCode;
}
package com.finansee.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;
import java.util.UUID;

@Data
public class SavingGoalDTO {
    private UUID id;
    private String title;
    private BigDecimal targetAmount;
    private BigDecimal savedAmount;
    private Date deadline;
    private String status; // ACTIVE / COMPLETED

    // Persentase progres (bisa dihitung di frontend atau backend)
    private double progressPercentage;
}
package com.finansee.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Data
public class GoalRequestDTO {
    private String title;
    private BigDecimal targetAmount;
    private BigDecimal savedAmount;
    private Date deadline;
    private String status = "ACTIVE";
}
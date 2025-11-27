package com.finansee.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.UUID;

@Data
public class ContributionRequestDTO {
    private UUID goalId;
    private BigDecimal amount;
}
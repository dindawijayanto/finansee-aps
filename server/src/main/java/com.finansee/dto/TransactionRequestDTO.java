package com.finansee.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class TransactionRequestDTO {
    private String title;
    private BigDecimal amount;
    private String type;
    private UUID categoryId;
    private String note;
    private LocalDateTime dateTime = LocalDateTime.now();
}
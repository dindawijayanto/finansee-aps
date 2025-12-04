package com.finansee.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;
import java.util.UUID;

@Data
public class TransactionResponseDTO {
    private UUID id;
    private String title;
    private BigDecimal amount;
    private String type;
    private String note;
    private Date date;
    private String categoryName;
    private String categoryIconUrl;
}
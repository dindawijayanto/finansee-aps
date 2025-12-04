package com.finansee.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.UUID;

@Data
public class AccountDTO {
    private UUID id;
    private String name; // e.g. "BCA", "Dompet Tunai"
    private String type; // e.g. "BANK", "CASH"
    private BigDecimal balance;
    private String currency;
}
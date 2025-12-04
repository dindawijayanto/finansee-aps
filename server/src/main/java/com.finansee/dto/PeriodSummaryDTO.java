package com.finansee.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PeriodSummaryDTO {
    // startDate ini bisa berarti:
    // - Tanggal hari itu (jika Daily)
    // - Tanggal awal minggu (jika Weekly)
    // - Tanggal awal bulan (jika Monthly)
    private LocalDate startDate;

    private BigDecimal income = BigDecimal.ZERO;
    private BigDecimal expense = BigDecimal.ZERO;

    // Opsional: Jika ingin hitung net (Pemasukan - Pengeluaran)
    public BigDecimal getNetFlow() {
        return income.subtract(expense);
    }
}
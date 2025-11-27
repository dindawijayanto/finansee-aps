package com.finansee.service;

import com.finansee.dto.DailySummaryDTO;
import com.finansee.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.sql.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AnalysisService {
    @Autowired private TransactionRepository transactionRepository;

    public List<DailySummaryDTO> getDailySummary() {
        List<Object[]> results = transactionRepository.findDailySummaryData();

        return results.stream()
                .map(row -> {
                    DailySummaryDTO dto = new DailySummaryDTO();
                    // Konversi dari java.sql.Date (hasil CAST SQL Server) ke LocalDate
                    dto.setDate(((Date) row[0]).toLocalDate());
                    dto.setIncome((BigDecimal) row[1]);
                    dto.setExpense((BigDecimal) row[2]);
                    return dto;
                })
                .collect(Collectors.toList());
    }
}
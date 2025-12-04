package com.finansee.service;

import com.finansee.dto.PeriodSummaryDTO;
import com.finansee.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AnalysisService {

    @Autowired private TransactionRepository transactionRepository;

    public List<PeriodSummaryDTO> getAnalysis(UUID accountId, String periodType) {
        // 1. Ambil data dasar (Harian) dari Database
        List<Object[]> rawData = transactionRepository.findDailySummaryDataByAccount(accountId);

        // Konversi ke DTO objek dulu
        List<PeriodSummaryDTO> dailyData = rawData.stream().map(row -> {
            PeriodSummaryDTO dto = new PeriodSummaryDTO();
            if (row[0] != null) dto.setStartDate(((Date) row[0]).toLocalDate());
            dto.setIncome(row[1] != null ? (BigDecimal) row[1] : BigDecimal.ZERO);
            dto.setExpense(row[2] != null ? (BigDecimal) row[2] : BigDecimal.ZERO);
            return dto;
        }).collect(Collectors.toList());

        // 2. Lakukan Pengelompokan sesuai permintaan (Aggregation)
        switch (periodType.toUpperCase()) {
            case "WEEKLY":
                return groupByWeek(dailyData);
            case "MONTHLY":
                return groupByMonth(dailyData);
            case "DAILY":
            default:
                return dailyData; // Kembalikan apa adanya
        }
    }

    // Logic menggabungkan data harian menjadi mingguan
    private List<PeriodSummaryDTO> groupByWeek(List<PeriodSummaryDTO> dailies) {
        Map<LocalDate, PeriodSummaryDTO> map = new HashMap<>();

        for (PeriodSummaryDTO day : dailies) {
            // Cari hari Senin di minggu tanggal tersebut
            LocalDate startOfWeek = day.getStartDate().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));

            map.putIfAbsent(startOfWeek, new PeriodSummaryDTO());
            PeriodSummaryDTO weekSummary = map.get(startOfWeek);

            weekSummary.setStartDate(startOfWeek);
            weekSummary.setIncome(weekSummary.getIncome().add(day.getIncome()));
            weekSummary.setExpense(weekSummary.getExpense().add(day.getExpense()));
        }

        // Urutkan berdasarkan tanggal
        return map.values().stream()
                .sorted(Comparator.comparing(PeriodSummaryDTO::getStartDate))
                .collect(Collectors.toList());
    }

    // Logic menggabungkan data harian menjadi bulanan
    private List<PeriodSummaryDTO> groupByMonth(List<PeriodSummaryDTO> dailies) {
        Map<LocalDate, PeriodSummaryDTO> map = new HashMap<>();

        for (PeriodSummaryDTO day : dailies) {
            // Ubah tanggal menjadi tanggal 1 bulan tersebut (01-Jan-2025, 01-Feb-2025, dst)
            LocalDate startOfMonth = day.getStartDate().withDayOfMonth(1);

            map.putIfAbsent(startOfMonth, new PeriodSummaryDTO());
            PeriodSummaryDTO monthSummary = map.get(startOfMonth);

            monthSummary.setStartDate(startOfMonth);
            monthSummary.setIncome(monthSummary.getIncome().add(day.getIncome()));
            monthSummary.setExpense(monthSummary.getExpense().add(day.getExpense()));
        }

        return map.values().stream()
                .sorted(Comparator.comparing(PeriodSummaryDTO::getStartDate))
                .collect(Collectors.toList());
    }
}
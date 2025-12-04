package com.finansee.controller;

import com.finansee.dto.PeriodSummaryDTO;
import com.finansee.service.AnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/analysis")
public class AnalysisController {
    @Autowired private AnalysisService analysisService;

    // Contoh request: GET /api/analysis?accountId=...&type=MONTHLY
    @GetMapping
    public List<PeriodSummaryDTO> getAnalysis(
            @RequestParam UUID accountId,
            @RequestParam(defaultValue = "DAILY") String type) { // Default DAILY jika tidak diisi
        return analysisService.getAnalysis(accountId, type);
    }
}
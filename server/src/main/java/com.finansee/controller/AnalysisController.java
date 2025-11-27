package com.finansee.controller;

import com.finansee.dto.DailySummaryDTO;
import com.finansee.service.AnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/analysis")
public class AnalysisController {
    @Autowired private AnalysisService analysisService;

    @GetMapping("/daily")
    public List<DailySummaryDTO> getDailySummary() {
        return analysisService.getDailySummary();
    }
}
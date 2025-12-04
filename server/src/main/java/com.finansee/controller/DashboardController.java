package com.finansee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.finansee.dto.DashboardResponse;
import com.finansee.service.DashboardService;
import java.util.UUID;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    // GET /api/dashboard/summary?accountId=...
    @GetMapping("/summary")
    public DashboardResponse getSummary(@RequestParam UUID accountId) {
        return dashboardService.getDashboardData(accountId);
    }
}
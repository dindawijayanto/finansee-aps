package com.finansee.controller;

import com.finansee.dto.ContributionRequestDTO;
import com.finansee.dto.GoalRequestDTO;
import com.finansee.entity.SavingGoal;
import com.finansee.service.GoalService;
import com.finansee.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/goals")
public class GoalController {
    @Autowired private GoalService goalService;
    @Autowired private TransactionService transactionService;

    // POST /api/goals?accountId=...
    @PostMapping
    public ResponseEntity<SavingGoal> createGoal(
            @RequestParam UUID accountId,
            @RequestBody GoalRequestDTO dto) {
        try {
            SavingGoal newGoal = goalService.createGoal(accountId, dto);
            return new ResponseEntity<>(newGoal, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // POST /api/goals/contribute?accountId=...
    @PostMapping("/contribute")
    public ResponseEntity<Void> contributeToGoal(
            @RequestParam UUID accountId,
            @RequestBody ContributionRequestDTO dto) {
        try {
            transactionService.contributeToGoal(accountId, dto);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
package com.finansee.controller;

import com.finansee.dto.GoalRequestDTO;
import com.finansee.entity.SavingGoal;
import com.finansee.service.GoalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/goals")
public class GoalController {
    @Autowired private GoalService goalService;

    @PostMapping
    public ResponseEntity<SavingGoal> createGoal(@RequestBody GoalRequestDTO dto) {
        try {
            SavingGoal newGoal = goalService.createGoal(dto);
            return new ResponseEntity<>(newGoal, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
package com.finansee.service;

import com.finansee.dto.GoalRequestDTO;
import com.finansee.entity.SavingGoal;
import com.finansee.repository.SavingsGoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.ZoneId;

@Service
public class GoalService {
    @Autowired private SavingsGoalRepository goalRepository;

    public SavingGoal createGoal(GoalRequestDTO dto) {
        SavingGoal goal = convertToEntity(dto);
        return goalRepository.save(goal);
    }

    private SavingGoal convertToEntity(GoalRequestDTO dto) {
        SavingGoal entity = new SavingGoal();
        entity.setTitle(dto.getTitle());
        entity.setTargetAmount(dto.getTargetAmount());
        entity.setCurrentAmount(dto.getSavedAmount());
        entity.setStatus(dto.getStatus());
        entity.setColorCode("#6A5ACD");

        if (dto.getDeadline() != null) {
            entity.setDeadline(
                    dto.getDeadline().toInstant()
                            .atZone(ZoneId.systemDefault())
                            .toLocalDateTime()
            );
        }

        return entity;
    }
}
package com.finansee.controller;

import com.finansee.dto.TransactionRequestDTO;
import com.finansee.dto.TransactionResponseDTO; // Import DTO Response
import com.finansee.entity.Transaction;
import com.finansee.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    @Autowired private TransactionService transactionService;

    // FIX: Mengembalikan List<TransactionResponseDTO> bukan Transaction Entity
    @GetMapping
    public List<TransactionResponseDTO> getTransactions(@RequestParam UUID accountId) {
        List<Transaction> transactions = transactionService.findTransactionsByAccount(accountId);

        // Mapping Entity ke DTO
        return transactions.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<Transaction> createTransaction(
            @RequestParam UUID accountId,
            @RequestBody TransactionRequestDTO dto) {

        Transaction newTransaction = transactionService.createTransaction(accountId, dto);
        return ResponseEntity.ok(newTransaction);
    }

    // Helper: Konversi Entity ke DTO
    private TransactionResponseDTO convertToDto(Transaction t) {
        TransactionResponseDTO dto = new TransactionResponseDTO();
        dto.setId(t.getId());
        dto.setTitle(t.getTitle());
        dto.setAmount(t.getAmount());
        dto.setType(t.getType());
        dto.setNote(t.getNote());
        dto.setDate(t.getDate());

        if (t.getCategory() != null) {
            dto.setCategoryName(t.getCategory().getName());
            dto.setCategoryIconUrl(t.getCategory().getIcon());
        } else {
            dto.setCategoryName("Uncategorized");
        }

        return dto;
    }
}
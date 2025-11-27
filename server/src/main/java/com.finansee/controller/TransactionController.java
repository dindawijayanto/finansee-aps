package com.finansee.controller;

import com.finansee.dto.TransactionRequestDTO;
import com.finansee.entity.Transaction;
import com.finansee.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    @Autowired private TransactionService transactionService;

    // NEW FIX: Method untuk merespons GET request
    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionService.findAllTransactions();
    }

    @PostMapping
    public ResponseEntity<Transaction> createTransaction(@RequestBody TransactionRequestDTO dto) {
        Transaction newTransaction = transactionService.createTransaction(dto);
        return ResponseEntity.ok(newTransaction);
    }
}
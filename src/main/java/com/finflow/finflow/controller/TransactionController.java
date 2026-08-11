package com.finflow.finflow.controller;

import com.finflow.finflow.model.Transaction;
import com.finflow.finflow.service.TransactionService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/account/{accountId}")
    public Transaction createTransaction(
            @PathVariable Long accountId,
            @Valid @RequestBody Transaction transaction) {

        return transactionService.createTransaction(
                accountId,
                transaction
        );
    }

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }

    @GetMapping("/{id}")
    public Transaction getTransactionById(@PathVariable Long id) {
        return transactionService.getTransactionById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
    }
}
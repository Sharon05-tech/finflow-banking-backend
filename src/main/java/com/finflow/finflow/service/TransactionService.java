package com.finflow.finflow.service;

import com.finflow.finflow.model.Account;
import com.finflow.finflow.model.Transaction;
import com.finflow.finflow.repository.AccountRepository;
import com.finflow.finflow.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import com.finflow.finflow.exception.InsufficientBalanceException;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionService(
            TransactionRepository transactionRepository,
            AccountRepository accountRepository) {

        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    public Transaction createTransaction(
            Long accountId,
            Transaction transaction) {

        Account account = accountRepository
                .findById(accountId)
                .orElse(null);

        if (account == null) {
            return null;
        }

        if (transaction.getAmount() <= 0) {
            return null;
        }

        if (transaction.getType().equalsIgnoreCase("DEBIT")) {

            if (account.getBalance() < transaction.getAmount()) {
    throw new InsufficientBalanceException(
            "Insufficient balance for this transaction"
    );
}

            account.setBalance(
                    account.getBalance() - transaction.getAmount()
            );

        } else if (transaction.getType().equalsIgnoreCase("CREDIT")) {

            account.setBalance(
                    account.getBalance() + transaction.getAmount()
            );

        } else {
            return null;
        }

        transaction.setAccount(account);

        accountRepository.save(account);

        return transactionRepository.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id).orElse(null);
    }

    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }
}

package com.app.librarymanagement.service;

import com.app.librarymanagement.dto.TransactionDTO;
import com.app.librarymanagement.model.Transaction;

import java.util.List;

public interface TransactionService {

    public List<Transaction> findAll();

    public String createTransaction(TransactionDTO transactionDTO);
    public Transaction returnBook(int t_id);
}

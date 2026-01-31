package com.app.librarymanagement.controller;

import com.app.librarymanagement.dto.TransactionDTO;
import com.app.librarymanagement.model.Transaction;
import com.app.librarymanagement.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/transaction")
public class TransactionController {
    @Autowired
    TransactionService transactionService;
    @PostMapping("/addTransaction")
    public String createTransaction(@RequestBody TransactionDTO transactionDTO) {
        return transactionService.createTransaction(transactionDTO);
    }

    @GetMapping("/findAll")
    public List<Transaction> findAll() {
        return transactionService.findAll();
    }

    @GetMapping("/return/{t_id}")
    public Transaction returnBook(@PathVariable int t_id) {
        //System.out println(boo+" "+cardId);
        return transactionService.returnBook(t_id);
    }
}

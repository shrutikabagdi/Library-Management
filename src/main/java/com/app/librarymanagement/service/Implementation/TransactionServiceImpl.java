package com.app.librarymanagement.service.Implementation;

import com.app.librarymanagement.Enums.TransactionStatus;
import com.app.librarymanagement.dto.TransactionDTO;
import com.app.librarymanagement.model.Book;
import com.app.librarymanagement.model.Card;
import com.app.librarymanagement.model.Transaction;
import com.app.librarymanagement.repository.BookRepository;
import com.app.librarymanagement.repository.CardRepository;
import com.app.librarymanagement.repository.TransactionRepository;
import com.app.librarymanagement.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    CardRepository cardRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private BookRepository bookRepository;

    public String createTransaction(TransactionDTO transactionDTO) {
        Book b = bookRepository.findById(transactionDTO.getBookId()).orElse(null);
        Card c = cardRepository.findById(transactionDTO.getCardId()).orElse(null);

        Transaction t = new Transaction();
        t.setCard(c);
        t.setBook(b);
        t.setTransactionStatus(transactionDTO.getTransactionStatus());
        transactionRepository.save(t);

        return "Book Issued";
    }

    public List<Transaction> findAll(){
        return  transactionRepository.findAll();
    }
    public Transaction returnBook(int t_id) {
        Transaction t = transactionRepository.findById(t_id).orElse(null);
        t.setTransactionStatus(TransactionStatus.SUBMITTED);
        long days = ChronoUnit.DAYS.between(
                t.getIssueDate()
                        .toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate(),
                LocalDate.now()
        );
        System.out.println(days);
        t.setAmount(days*t.getBook().getRentPrice());
        transactionRepository.save(t);
        return t;
    }

}

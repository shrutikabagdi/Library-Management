package com.app.librarymanagement.repository;

import com.app.librarymanagement.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction,Integer> {
    Optional<Transaction> findByBookIdAndCard_cardId(int bookId, int card_Id);

}

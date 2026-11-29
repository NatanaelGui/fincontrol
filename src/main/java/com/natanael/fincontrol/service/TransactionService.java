package com.natanael.fincontrol.service;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.natanael.fincontrol.model.Transaction;
import com.natanael.fincontrol.repository.TransactionRepository;

@Service
public class TransactionService {
    
    private TransactionRepository transactionRepository;
    
    public TransactionService (TransactionRepository transactionRepository){
        this.transactionRepository = transactionRepository;
    }

    public List<Transaction> getTransactionServise() {
        return transactionRepository.listAll();
    }

    public Transaction getByIDTransactionServise(UUID id) {
        return this.transactionRepository.getByID(id);
    }

    public Transaction postTransactionServise(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    public Transaction updateTransactions(UUID id, Transaction update) {
        
        return this.transactionRepository.update(id, update);
    }

    public ResponseEntity<Void> deleteTransactions(UUID id){

        return this.transactionRepository.delete(id);
    }
}
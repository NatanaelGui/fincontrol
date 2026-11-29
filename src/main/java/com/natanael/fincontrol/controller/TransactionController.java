package com.natanael.fincontrol.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.natanael.fincontrol.model.Transaction;
import com.natanael.fincontrol.service.TransactionService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController 
@RequestMapping("/api/transaction")
public class TransactionController {
    
    private TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping()
    public List<Transaction> getTransactionList(){

        return transactionService.getTransactionServise();        
    }

    @GetMapping("/{id}")
    public Transaction getTransactionByID(@PathVariable UUID id){

        return transactionService.getByIDTransactionServise(id);
    }

    @PostMapping()
    public Transaction postTransaction(@RequestBody Transaction transaction) {
                
        return transactionService.postTransactionServise(transaction);
    }

    @PutMapping("/{id}")
    public Transaction putTransaction(@PathVariable UUID id, @RequestBody Transaction update) {
                        
        return this.transactionService.updateTransactions(id, update);
    }   
    
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable UUID id){
        
        return this.transactionService.deleteTransactions(id);
    }
}

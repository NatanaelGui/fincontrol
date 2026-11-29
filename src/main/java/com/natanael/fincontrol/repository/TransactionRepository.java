package com.natanael.fincontrol.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import com.natanael.fincontrol.model.Transaction;

@Repository 
public class TransactionRepository {
    
    private final List<Transaction> dbTransaction = new ArrayList<>();    

    public Transaction save(Transaction transaction) {
        
        transaction.setId(UUID.randomUUID());
        transaction.setData(LocalDate.now());
        
        this.dbTransaction.add(transaction);
        return transaction;
    }

    public List<Transaction> listAll() {        

        return this.dbTransaction;
    }

    public Transaction getByID(UUID id) {        

        for (Transaction t : dbTransaction){
            if(id.equals(t.getId())){
                return t;
            }
        }
        
        return null;
    }

    public Transaction update(UUID id, Transaction update){
        
        for (Transaction t : dbTransaction) {
            if (id.equals(t.getId())) {
                
                this.dbTransaction.remove(t);
                return save(update);
            }
        }
        
        return null;
    }
    
    public ResponseEntity<Void> delete(UUID id) {

        for (Transaction t : dbTransaction) {
            if (id.equals(t.getId())) {
                this.dbTransaction.remove(t);
                return ResponseEntity.noContent().build();
            }            
        }

        return ResponseEntity.internalServerError().build();
    }
}

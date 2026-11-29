package com.natanael.fincontrol.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import com.natanael.fincontrol.model.enums.TypeTransaction;

public class Transaction {
    private UUID id;
    private String description;
    private BigDecimal value;
    private TypeTransaction typeTransaction;
    private String category;
    private LocalDate data;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public TypeTransaction getTypeTransaction() {
        return typeTransaction;
    }

    public void setTypeTransaction(TypeTransaction typeTransaction) {
        this.typeTransaction = typeTransaction;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

}

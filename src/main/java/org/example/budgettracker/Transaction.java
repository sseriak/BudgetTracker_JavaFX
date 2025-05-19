package org.example.budgettracker;

import java.time.LocalDate;
import java.util.UUID;

public abstract class Transaction {
    private String id;
    private double amount;
    private LocalDate date;
    private boolean regular;
    private String category;

    public Transaction() {}

    public Transaction(double amount, LocalDate date, boolean regular, String category) {
        this.id = UUID.randomUUID().toString();
        this.amount = amount;
        this.date = date;
        this.regular = regular;
        this.category = category;
    }

    public String getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public boolean isRegular() {
        return regular;
    }

    public void setRegular(boolean regular) {
        this.regular = regular;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}

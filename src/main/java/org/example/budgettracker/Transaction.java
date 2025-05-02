package org.example.budgettracker;

import java.util.UUID;

public abstract class Transaction {
    private final String id;
    private double amount;
    private String date;
    private boolean isRegular;
    private String category;

    public Transaction(double amount, String date, boolean isRegular, String category) {
        this.id = UUID.randomUUID().toString();
        this.amount = amount;
        this.date = date;
        this.isRegular = isRegular;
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

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public boolean isRegular() {
        return isRegular;
    }

    public void setRegular(boolean regular) {
        isRegular = regular;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}

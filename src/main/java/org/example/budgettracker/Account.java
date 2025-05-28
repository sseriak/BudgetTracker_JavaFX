package org.example.budgettracker;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class Account implements Comparable<Account> {
    private String id;
    private String name;
    private double currentAmount;

    public Account() {
        super();
    }

    public Account(String name, double currentAmount) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.currentAmount = currentAmount;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCurrentAmount() {
        return currentAmount;
    }

    public void setCurrentAmount(double currentAmount) {
        this.currentAmount = currentAmount;
    }

    public void charge(double quantity) {
        currentAmount -= quantity;
    }

    public void add(double quantity) {
        currentAmount += quantity;
    }

    @Override
    public int compareTo(@NotNull Account o) {
        return this.name.compareTo(o.name);
    }
}

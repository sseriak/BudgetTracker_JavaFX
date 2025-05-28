package org.example.budgettracker;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class ExpenseCategory implements Comparable<ExpenseCategory>  {
    private String id;
    private String name;

    public ExpenseCategory() {
        super();
    }

    public ExpenseCategory(String name) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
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

    @Override
    public int compareTo(@NotNull ExpenseCategory o) {
        return this.name.compareTo(o.name);
    }
}

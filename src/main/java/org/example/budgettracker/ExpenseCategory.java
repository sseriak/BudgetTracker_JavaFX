package org.example.budgettracker;

import java.util.UUID;

public class ExpenseCategory {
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
}

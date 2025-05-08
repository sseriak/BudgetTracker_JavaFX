package org.example.budgettracker;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("expense")

public class Expense extends Transaction {
    private String chargedFrom;

    public Expense() {
        super();
    }

    public Expense(double amount, String date, boolean isRegular, String category, String chargedFrom) {
        super(amount, date, isRegular, category);
        this.chargedFrom = chargedFrom;
    }

    public String getChargedFrom() {
        return chargedFrom;
    }

    public void setChargedFrom(String chargedFrom) {
        this.chargedFrom = chargedFrom;
    }
}

package org.example.budgettracker;

//import com.fasterxml.jackson.annotation.JsonTypeName;
//
//@JsonTypeName("expense")

import java.time.LocalDate;

public class Expense extends Transaction {
    private String chargedFrom;

    public Expense() {

    }

    public Expense(double amount, LocalDate date, boolean isRegular, String category, String chargedFrom) {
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

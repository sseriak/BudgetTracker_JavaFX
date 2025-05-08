package org.example.budgettracker;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("income")

public class Income extends Transaction {
    private String depositTo;

    public Income() {
        super();
    }

    public Income(double amount, String date, boolean isRegular, String category, String depositTo) {
        super(amount, date, isRegular, category);
        this.depositTo = depositTo;
    }

    public String getDepositTo() {
        return depositTo;
    }

    public void setDepositTo(String depositTo) {
        this.depositTo = depositTo;
    }
}

package org.example.budgettracker;

//import com.fasterxml.jackson.annotation.JsonTypeName;
//
//@JsonTypeName("income")

import java.time.LocalDate;

public class Income extends Transaction {
    private String depositTo;

    public Income() {

    }

    public Income(double amount, LocalDate date, boolean isRegular, String category, String depositTo) {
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

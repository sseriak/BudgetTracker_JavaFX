package org.example.budgettracker;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class DataFilterManager {
    private final DataManager dataManager;
    private LocalDate startDate;
    private LocalDate endDate;
    private String transactionType;

    public DataFilterManager(DataManager dataManager) {
        this.dataManager = dataManager;
        endDate = LocalDate.now();
        startDate = endDate.withDayOfMonth(1);
        transactionType = "all";
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setTransactionType(String type) {
        this.transactionType = type;
    }

    public ArrayList<Transaction> getFilteredTransactions() {
        ArrayList<Transaction> transactionsToFilter = switch (transactionType) {
            case "expense" -> new ArrayList<>(dataManager.getExpenses());
            case "income" -> new ArrayList<>(dataManager.getIncomes());
            default -> new ArrayList<>(dataManager.getTransactions());
        };
        return transactionsToFilter.stream()
                .filter(transaction -> {
                    LocalDate transactionDate = transaction.getDate();
                    return ((transactionDate.isEqual(startDate) || transactionDate.isAfter(startDate)) &&
                            (transactionDate.isEqual(endDate) || transactionDate.isBefore(endDate)));
                })
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public double calculateBalance(ArrayList<Transaction> transactions) {
        return transactions.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }
}

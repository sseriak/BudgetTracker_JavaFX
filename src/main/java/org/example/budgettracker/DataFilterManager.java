package org.example.budgettracker;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;

public class DataFilterManager {
    private final DataManager dataManager;
    private LocalDate startDate;
    private LocalDate endDate;
    private String transactionType;
    private String transactionAccount;
    public enum SortOption {
        DATE_ASC,
        DATE_DESC,
        CATEGORY_ASC,
        CATEGORY_DESC,
        AMOUNT_ASC,
        AMOUNT_DESC
    }

    private SortOption sortOption;

    public DataFilterManager(DataManager dataManager) {
        this.dataManager = dataManager;
        endDate = LocalDate.now();
        startDate = endDate.withDayOfMonth(1);
        transactionType = "all";
        transactionAccount = "All accounts";
        sortOption = SortOption.DATE_DESC;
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

    public void setTransactionAccount(String accountName) {
        this.transactionAccount = accountName;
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
                .filter(transaction -> {
                    if (transactionAccount == null) return true;
                    if (transactionAccount.equals("All accounts")) return true;

                    if (transaction instanceof Expense expense) {
                        return expense.getChargedFrom().equals(transactionAccount);
                    } else if (transaction instanceof Income income) {
                        return income.getDepositTo().equals(transactionAccount);
                    }
                    return false;
                })
                .sorted(getComparator())
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public double calculateBalance(ArrayList<Transaction> transactions) {
        return transactions.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }


    public void setSortOption(SortOption value) {
        this.sortOption = value;
    }

    public SortOption getSortOption() {
       return this.sortOption;
    }


    private Comparator<Transaction> getComparator() {
        return switch (sortOption) {
            case DATE_ASC -> Comparator.comparing(Transaction::getDate);
            case DATE_DESC -> Comparator.comparing(Transaction::getDate).reversed();
            case CATEGORY_ASC -> Comparator.comparing(Transaction::getCategory);
            case CATEGORY_DESC -> Comparator.comparing(Transaction::getCategory).reversed();
            case AMOUNT_ASC -> Comparator.comparing(Transaction::getAmount);
            case AMOUNT_DESC -> Comparator.comparing(Transaction::getAmount).reversed();
        };
    }
}

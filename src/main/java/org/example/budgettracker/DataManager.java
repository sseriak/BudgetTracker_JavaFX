package org.example.budgettracker;

import java.io.*;
import java.util.ArrayList;
import java.util.stream.Collectors;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.core.type.TypeReference;

public class DataManager {

    private final String TRANSACTIONS_FILE_NAME = "src/data/transactions.json";
    private final String ACCOUNTS_FILE_NAME = "src/data/accounts.json";
    private final String CATEGORIES_FILE_NAME = "src/data/categories.json";

    private final ObjectMapper objectMapper = new ObjectMapper();

    private final ArrayList<Transaction> transactions;
    private final ArrayList<Account> accounts;
    private final ArrayList<ExpenseCategory> expenseCategories;

    public DataManager() {
        transactions = loadTransactions();
        accounts = loadAccounts();
        expenseCategories = loadExpenseCategories();
    }

    // --------- TRANSACTIONS ------------------------------------------

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
        saveTransactions();
    }

    public void deleteTransaction(String id) {
        transactions.removeIf(transaction -> transaction.getId().equals(id));
        saveTransactions();
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public void saveTransactions() {
        try (Writer writer = new FileWriter(TRANSACTIONS_FILE_NAME)) {
            ObjectWriter transactionWriter = objectMapper.writerWithDefaultPrettyPrinter();
            transactionWriter.writeValue(writer, transactions);
            System.out.println("Transactions have been saved");
        } catch (IOException e) {
            System.err.println("Transactions saving error: " + e.getMessage());
        }
    }

    public ArrayList<Transaction> loadTransactions() {
        try (Reader reader = new FileReader(TRANSACTIONS_FILE_NAME)) {
            return objectMapper.readValue(reader, new TypeReference<>() {});
        } catch (IOException e) {
            System.err.println("File not found or corrupted. Create a new list");
            return new ArrayList<>();
        }
    }

    // --------- ACCOUNTS ------------------------------------------

    public void addAccount(Account account) {
        accounts.add(account);
        saveAccounts();
    }

    public void deleteAccount(String id) {
        accounts.removeIf(account -> account.getId().equals(id));
        saveAccounts();
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    public void saveAccounts() {
        try (Writer writer = new FileWriter(ACCOUNTS_FILE_NAME)) {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(writer, accounts);
            System.out.println("Accounts have been saved");
        } catch (IOException e) {
            System.err.println("Accounts saving error: " + e.getMessage());
        }
    }

    public ArrayList<Account> loadAccounts() {
        try (Reader reader = new FileReader(ACCOUNTS_FILE_NAME)) {
            return objectMapper.readValue(reader, new TypeReference<ArrayList<Account>>() {});
        } catch (IOException e) {
            System.err.println("File not found or corrupted. Create a new list");
            return new ArrayList<>();
        }
    }

    public ArrayList<String> getAccountNames() {
        if (accounts != null) {
            return accounts.stream()
                    .map(Account::getName)
                    .collect(Collectors.toCollection(ArrayList::new));
        } else {
            return new ArrayList<>();
        }
    }

    // --------- EXPENSE CATEGORIES ------------------------------------------

    public void addExpenseCategory(ExpenseCategory category) {
        expenseCategories.add(category);
        saveExpenseCategories();
    }

    public void deleteExpenseCategory(String id) {
        expenseCategories.removeIf(category -> category.getId().equals(id));
        saveExpenseCategories();
    }

    public ArrayList<ExpenseCategory> getExpenseCategories() {
        return expenseCategories;
    }

    public void saveExpenseCategories() {
        try (Writer writer = new FileWriter(CATEGORIES_FILE_NAME)) {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(writer, expenseCategories);
            System.out.println("Categories have been saved");
        } catch (IOException e) {
            System.err.println("Categories saving error: " + e.getMessage());
        }
    }

    public ArrayList<ExpenseCategory> loadExpenseCategories() {
        try (Reader reader = new FileReader(CATEGORIES_FILE_NAME)) {
            return objectMapper.readValue(reader, new TypeReference<>() {});
        } catch (IOException e) {
            System.err.println("File not found or corrupted. Create a new list");
            return new ArrayList<>();
        }
    }

    public ArrayList<String> getExpenseCategoryNames() {
        if (expenseCategories != null) {
            return expenseCategories.stream()
                    .map(ExpenseCategory::getName)
                    .collect(Collectors.toCollection(ArrayList::new));
        } else {
            return new ArrayList<>();
        }

    }
}

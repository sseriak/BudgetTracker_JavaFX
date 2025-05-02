package org.example.budgettracker;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class DataManager {

    private final String TRANSACTIONS_FILE_NAME = "src/data/transactions.json";
    private final String ACCOUNTS_FILE_NAME = "src/data/accounts.json";
    private final String CATEGORIES_FILE_NAME = "src/data/categories.json";
    private final Gson gson = new Gson();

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
            gson.toJson(transactions, writer);
            System.out.println("Transactions have been saved");
        } catch (IOException e) {
            System.err.println("Transactions saving error: " + e.getMessage());
        }
    }

    public ArrayList<Transaction> loadTransactions() {
        try (Reader reader = new FileReader(TRANSACTIONS_FILE_NAME)) {
            Type listType = new TypeToken<ArrayList<Transaction>>() {}.getType();
            return gson.fromJson(reader, listType);
        } catch (IOException e) {
            System.err.println("File not found or corrupted. Create a new list");
            return new ArrayList<>();
        }
    }

    // --------- ACCOUNTS ------------------------------------------

    public void addAccount(Account account) {
        accounts.add(account);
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
            gson.toJson(accounts, writer);
            System.out.println("Accounts have been saved");
        } catch (IOException e) {
            System.err.println("Accounts saving error: " + e.getMessage());
        }
    }

    public ArrayList<Account> loadAccounts() {
        try (Reader reader = new FileReader(ACCOUNTS_FILE_NAME)) {
            Type listType = new TypeToken<ArrayList<Account>>() {}.getType();
            return gson.fromJson(reader, listType);
        } catch (IOException e) {
            System.err.println("File not found or corrupted. Create a new list");
            return new ArrayList<>();
        }
    }

    // --------- EXPENSE CATEGORIES ------------------------------------------

    public void addExpenseCategory(ExpenseCategory category) {
        expenseCategories.add(category);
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
            gson.toJson(expenseCategories, writer);
            System.out.println("Categories have been saved");
        } catch (IOException e) {
            System.err.println("Categories saving error: " + e.getMessage());
        }
    }

    public ArrayList<ExpenseCategory> loadExpenseCategories() {
        try (Reader reader = new FileReader(CATEGORIES_FILE_NAME)) {
            Type listType = new TypeToken<ArrayList<ExpenseCategory>>() {}.getType();
            return gson.fromJson(reader, listType);
        } catch (IOException e) {
            System.err.println("File not found or corrupted. Create a new list");
            return new ArrayList<>();
        }
    }
}

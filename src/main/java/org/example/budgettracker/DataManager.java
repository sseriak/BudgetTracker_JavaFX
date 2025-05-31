package org.example.budgettracker;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.TreeSet;
import java.util.stream.Collectors;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public class DataManager {
    private final String INCOMES_FILE_NAME = "src/data/incomes.json";
    private final String EXPENSES_FILE_NAME = "src/data/expenses.json";
    private final String ACCOUNTS_FILE_NAME = "src/data/accounts.json";
    private final String CATEGORIES_FILE_NAME = "src/data/categories.json";

    private final ObjectMapper objectMapper;

    private final ArrayList<Transaction> transactions;
    private ArrayList<Income> incomes;
    private ArrayList<Expense> expenses;
    private final TreeSet<Account> accounts;
    private final TreeSet<ExpenseCategory> expenseCategories;

    public DataManager() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        transactions = loadTransactions();
        accounts = loadAccounts();
        expenseCategories = loadExpenseCategories();
    }

    // --------- INCOMES ------------------------------------------

    public void addIncome(Income income) {
        incomes.add(income);
        saveIncomes();
        transactions.add(income);
//        transactions = loadTransactions();
    }

    public void deleteIncome(String id) {
        incomes.removeIf(income -> income.getId().equals(id));
        saveIncomes();
        transactions.removeIf(transaction -> transaction.getId().equals(id));
//        transactions = loadTransactions();
    }

    public ArrayList<Income> getIncomes() {
        return incomes;
    }

    public void saveIncomes() {
        try (Writer writer = new FileWriter(INCOMES_FILE_NAME)) {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(writer, incomes);
            System.out.println("Incomes have been saved");
        } catch (IOException e) {
            System.err.println("Incomes saving error: " + e.getMessage());
        }
    }

    public ArrayList<Income> loadIncomes() {
        try (Reader reader = new FileReader(INCOMES_FILE_NAME)) {
            return objectMapper.readValue(reader, new TypeReference<>() {});
        } catch (IOException e) {
//            e.printStackTrace();
            System.err.println("File not found or corrupted. Create a new list");
            return new ArrayList<>();
        }
    }

    // --------- EXPENSES ------------------------------------------

    public void addExpense(Expense expense) {
        expenses.add(expense);
        saveExpenses();
        transactions.add(expense);
//        transactions = loadTransactions();
    }

    public void deleteExpense(String id) {
        expenses.removeIf(expense -> expense.getId().equals(id));
        saveExpenses();
        transactions.removeIf(transaction -> transaction.getId().equals(id));
//        transactions = loadTransactions();
    }

    public ArrayList<Expense> getExpenses() {
        return expenses;
    }

    public void saveExpenses() {
        try (Writer writer = new FileWriter(EXPENSES_FILE_NAME)) {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(writer, expenses);
            System.out.println("Expenses have been saved");
        } catch (IOException e) {
            System.err.println("Expenses saving error: " + e.getMessage());
        }
    }

    public ArrayList<Expense> loadExpenses() {
        try (Reader reader = new FileReader(EXPENSES_FILE_NAME)) {
            return objectMapper.readValue(reader, new TypeReference<>() {});
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("File not found or corrupted. Create a new list");
            return new ArrayList<>();
        }
    }

    // --------- TRANSACTIONS ------------------------------------------

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public ArrayList<Transaction> loadTransactions() {
        incomes = loadIncomes();
        expenses = loadExpenses();
        ArrayList<Transaction> allTransactions = new ArrayList<>(incomes);
        allTransactions.addAll(expenses);
        return allTransactions;
    }

    // --------- ACCOUNTS ------------------------------------------

    public void addAccount(Account account) {
        accounts.add(account);
        saveAccounts();
    }

    public void editAccount(Account account, String newName, double newAmount) {
        account.setName(newName);
        account.setCurrentAmount(newAmount);
        saveAccounts();
    }

    public void deleteAccount(String id) {
        accounts.removeIf(account -> account.getId().equals(id));
        saveAccounts();
    }

    public TreeSet<Account> getAccounts() {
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

    public TreeSet<Account> loadAccounts() {
        try (Reader reader = new FileReader(ACCOUNTS_FILE_NAME)) {
            return objectMapper.readValue(reader, new TypeReference<TreeSet<Account>>() {});
        } catch (IOException e) {
            System.err.println("File not found or corrupted. Create a new list");
            return new TreeSet<>();
        }
    }

    public TreeSet<String> getAccountNames() {
        if (accounts != null) {
            return accounts.stream()
                    .map(Account::getName)
                    .collect(Collectors.toCollection(TreeSet::new));
        } else {
            return new TreeSet<>();
        }
    }

    // --------- EXPENSE CATEGORIES ------------------------------------------

    public void addExpenseCategory(ExpenseCategory category) {
        expenseCategories.add(category);
        saveExpenseCategories();
    }

    public void editExpenseCategory(ExpenseCategory category, String newCategoryName) {
        category.setName(newCategoryName);
        saveExpenseCategories();
    }

    public void deleteExpenseCategory(String id) {
        expenseCategories.removeIf(category -> category.getId().equals(id));
        saveExpenseCategories();
    }

    public TreeSet<ExpenseCategory> getExpenseCategories() {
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

    public TreeSet<ExpenseCategory> loadExpenseCategories() {
        try (Reader reader = new FileReader(CATEGORIES_FILE_NAME)) {
            return objectMapper.readValue(reader, new TypeReference<>() {});
        } catch (IOException e) {
            System.err.println("File not found or corrupted. Create a new list");
            return new TreeSet<>();
        }
    }

    public TreeSet<String> getExpenseCategoryNames() {
        if (expenseCategories != null) {
            return expenseCategories.stream()
                    .map(ExpenseCategory::getName)
                    .collect(Collectors.toCollection(TreeSet::new));
        } else {
            return new TreeSet<>();
        }

    }
}

package org.example.budgettracker;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class SetupSceneController {
    private Model model;
    private DataManager dataManager;
    private ArrayList<Account> accounts;
    private ArrayList<ExpenseCategory> expenseCategories;

    @FXML
    TextField accountNameInput;
    @FXML
    TextField accountAmountInput;

    @FXML
    TextField categoryNameInput;

    @FXML
    VBox accountsContainer;
    @FXML
    VBox expenseCategoriesContainer;

    public void setModel(Model model) {
        this.model = model;
        dataManager = model.getDataManager();
        loadAccounts();
        loadExpenseCategories();
    }

    private void loadAccounts() {
        accounts = dataManager.getAccounts();
    }

    private void loadExpenseCategories() {
        expenseCategories = dataManager.getExpenseCategories();
    }

    public void addNewAccount() {
        if (accountNameInput.getText().isBlank() ||
                accounts.stream().anyMatch(account -> account.getName().equals(accountNameInput.getText())) ||
                accountAmountInput.getText().isBlank())
            return;

        try {
            double amount = Double.parseDouble(accountAmountInput.getText());
            dataManager.addAccount(new Account(accountNameInput.getText(), amount));
        } catch (NumberFormatException e) {
            System.out.println("Enter the correct number");
        }

        dataManager.saveAccounts();
        loadAccounts();
        renderAccountsList();

        accountNameInput.clear();
        accountAmountInput.clear();
    }

    public void addNewCategory() {
        if (categoryNameInput.getText().isBlank() || expenseCategories.stream().anyMatch(category -> category.getName().equals(categoryNameInput.getText()))) return;

        dataManager.addExpenseCategory(new ExpenseCategory(categoryNameInput.getText()));

        dataManager.saveExpenseCategories();
        loadExpenseCategories();
        renderExpenseCategoriesList();

        categoryNameInput.clear();
    }


    public void renderAccountsList() {
        if (accounts == null) return;
        accountsContainer.getChildren().clear();

        for (Account account : accounts) {
            Label accountName = new Label("* " + account.getName());
            accountName.setPrefWidth(165);
            accountName.setPrefHeight(30);

            Label accountAmount = new Label(String.valueOf(account.getCurrentAmount()));
            accountAmount.setPrefWidth(50);
            accountAmount.setPrefHeight(30);

            Button editButton = new Button("ed");

            Button deleteButton = new Button("x");

            deleteButton.setOnAction( _ ->  {
                dataManager.deleteAccount(account.getId());
                loadAccounts();
                renderAccountsList();
            });

            HBox rowContainer = new HBox(accountName);

            rowContainer.getChildren().add(accountAmount);
            rowContainer.getChildren().add(editButton);
            rowContainer.getChildren().add(deleteButton);

            HBox.setMargin(accountName, new Insets(0,10,0,20));
            HBox.setMargin(accountAmount, new Insets(0,10,0,0));
            HBox.setMargin(editButton, new Insets(0,10,0,0));

            accountsContainer.getChildren().add(rowContainer);
        }
    }

    public void renderExpenseCategoriesList() {
        if (expenseCategories == null) return;
        expenseCategoriesContainer.getChildren().clear();

        for (ExpenseCategory category : expenseCategories) {
            Label categoryName = new Label("* " + category.getName());
            categoryName.setPrefWidth(190);
            categoryName.setPrefHeight(30);

            Button editButton = new Button("ed");

            Button deleteButton = new Button("x");

            deleteButton.setOnAction( _ ->  {
                dataManager.deleteExpenseCategory(category.getId());
                loadExpenseCategories();
                renderExpenseCategoriesList();
            });

            HBox rowContainer = new HBox(categoryName);

            rowContainer.getChildren().add(editButton);
            rowContainer.getChildren().add(deleteButton);

            HBox.setMargin(categoryName, new Insets(0,10,0,20));
            HBox.setMargin(editButton, new Insets(0,10,0,0));

            expenseCategoriesContainer.getChildren().add(rowContainer);
        }
    }

    public void toMain() {
        model.setCurrentView(Model.View.MAIN);
    }


}

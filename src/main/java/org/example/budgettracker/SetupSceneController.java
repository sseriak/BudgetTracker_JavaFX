package org.example.budgettracker;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.TreeSet;

public class SetupSceneController {
    private Model model;
    private DataManager dataManager;
    private TreeSet<Account> accounts;
    private TreeSet<ExpenseCategory> expenseCategories;

    @FXML TextField accountNameInput, accountAmountInput, categoryNameInput;
    @FXML VBox accountsContainer, expenseCategoriesContainer;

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

        loadAccounts();
        renderAccountsList();

        accountNameInput.clear();
        accountAmountInput.clear();
    }

    public void addNewCategory() {
        if (categoryNameInput.getText().isBlank()) return;

        dataManager.addExpenseCategory(new ExpenseCategory(categoryNameInput.getText()));

        loadExpenseCategories();
        renderExpenseCategoriesList();

        categoryNameInput.clear();
    }

    private HBox createAccountListRow(Account account) {
        Label accountName = new Label(account.getName());
        accountName.getStyleClass().add("account-name-list-label");
        TextField accountChangeNameInput = new TextField();
        accountChangeNameInput.getStyleClass().add("account-change-name-input");
        accountChangeNameInput.setManaged(false);
        accountChangeNameInput.setVisible(false);

        Label accountAmount = new Label(String.valueOf(account.getCurrentAmount()));
        accountAmount.getStyleClass().add("account-amount-list-label");
        TextField accountChangeAmountInput = new TextField();
        accountChangeAmountInput.getStyleClass().add("account-change-amount-input");
        accountChangeAmountInput.setManaged(false);
        accountChangeAmountInput.setVisible(false);

        Button editButton = new Button("⠇");
        editButton.getStyleClass().add("edit-button");

        Button saveButton = new Button("✓");
        saveButton.getStyleClass().add("save-button");
        saveButton.setManaged(false);
        saveButton.setVisible(false);

        Button deleteButton = new Button("x");
        deleteButton.getStyleClass().add("delete-button");

        HBox rowContainer = new HBox(accountName, accountChangeNameInput, accountAmount, accountChangeAmountInput, editButton, saveButton, deleteButton);
        rowContainer.setPrefHeight(20);
        rowContainer.setMinHeight(20);
        VBox.setMargin(rowContainer, new Insets(0,0,5,0));
        HBox.setMargin(accountName, new Insets(0,5,0,0));
        HBox.setMargin(accountChangeNameInput, new Insets(0,5,0,0));
        HBox.setMargin(accountAmount, new Insets(0,10,0,0));
        HBox.setMargin(accountChangeAmountInput, new Insets(0,10,0,0));
        HBox.setMargin(editButton, new Insets(0,5,0,0));
        HBox.setMargin(saveButton, new Insets(0,5,0,0));

        editButton.setOnAction(_-> {
            accountChangeNameInput.setText(account.getName());
            accountChangeAmountInput.setText(String.valueOf(account.getCurrentAmount()));

            toggleVisibility(accountName, accountChangeNameInput);
            toggleVisibility(accountAmount, accountChangeAmountInput);
            toggleVisibility(editButton, saveButton);
        });

        saveButton.setOnAction(_-> {
            if (accountChangeNameInput.getText().isBlank() || accountChangeAmountInput.getText().isBlank()) return;

            dataManager.editAccount(account, accountChangeNameInput.getText(), Double.parseDouble(accountChangeAmountInput.getText()));

            toggleVisibility(accountChangeNameInput, accountName);
            toggleVisibility(accountChangeAmountInput, accountAmount);
            toggleVisibility(saveButton, editButton);

            renderAccountsList();
        });

        deleteButton.setOnAction( _ ->  {
            if (editButton.isVisible()) {
                dataManager.deleteAccount(account.getId());
                loadAccounts();
                renderAccountsList();
            } else {
                toggleVisibility(accountChangeNameInput, accountName);
                toggleVisibility(accountChangeAmountInput, accountAmount);
                toggleVisibility(saveButton, editButton);
            }
        });

        return rowContainer;
    }

    public void renderAccountsList() {
        if (accounts == null) return;
        accountsContainer.getChildren().clear();

        for (Account account : accounts) {
            accountsContainer.getChildren().add(createAccountListRow(account));
        }
    }

    private HBox createExpenseCategoryListRow(ExpenseCategory category) {
        Label categoryName = new Label(category.getName());
        categoryName.getStyleClass().add("category-name-list-label");
        TextField categoryNameListInput = new TextField();
        categoryNameListInput.getStyleClass().add("category-name-list-input");
        categoryNameListInput.setManaged(false);
        categoryNameListInput.setVisible(false);

        Button editButton = new Button("⠇");
        editButton.getStyleClass().add("edit-button");

        Button saveButton = new Button("✓");
        saveButton.getStyleClass().add("save-button");
        saveButton.setManaged(false);
        saveButton.setVisible(false);

        Button deleteButton = new Button("x");
        deleteButton.getStyleClass().add("delete-button");

        HBox rowContainer = new HBox(categoryName, categoryNameListInput, editButton, saveButton, deleteButton);

        HBox.setMargin(categoryName, new Insets(0,10,0,20));
        HBox.setMargin(categoryNameListInput, new Insets(0,10,0,20));
        HBox.setMargin(editButton, new Insets(0,5,0,0));
        HBox.setMargin(saveButton, new Insets(0,5,0,0));

        editButton.setOnAction(_-> {
            categoryNameListInput.setText(category.getName());

            toggleVisibility(categoryName, categoryNameListInput);
            toggleVisibility(editButton, saveButton);
        });

        saveButton.setOnAction(_-> {
            if (categoryNameListInput.getText().isBlank()) return;

            dataManager.editExpenseCategory(category, categoryNameListInput.getText());

            toggleVisibility(categoryNameListInput, categoryName);
            toggleVisibility(saveButton, editButton);

            renderExpenseCategoriesList();
        });

        deleteButton.setOnAction( _ ->  {
            if (editButton.isVisible()) {
                dataManager.deleteExpenseCategory(category.getId());
                loadExpenseCategories();
                renderExpenseCategoriesList();
            } else {
                toggleVisibility(categoryNameListInput, categoryName);
                toggleVisibility(saveButton, editButton);
            }

        });

        return rowContainer;
    }

    public void renderExpenseCategoriesList() {
        if (expenseCategories == null) return;
        expenseCategoriesContainer.getChildren().clear();

        for (ExpenseCategory category : expenseCategories) {
            expenseCategoriesContainer.getChildren().add(createExpenseCategoryListRow(category));
        }
    }

    private void toggleVisibility(Node toHide, Node toShow) {
        toHide.setManaged(false);
        toHide.setVisible(false);
        toShow.setManaged(true);
        toShow.setVisible(true);
    }

    public void goToMainScene() {
        model.setCurrentView(Model.View.MAIN);
    }


}

package org.example.budgettracker;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class InfoSceneController {
    private Model model;
    private DataManager dataManager;
    private DataFilterManager dataFilterManager;
    private TreeSet<String> accountNames;
    private List<Button> transactionButtons;
    private List<Button> dateButtons;


    @FXML VBox tableContainer;
    @FXML Button allButton, expensesButton, incomesButton, dayButton, weekButton, monthButton, pickDateButton;
    @FXML DatePicker fromDatePicker, toDatePicker;
    @FXML Label balanceLabel;
    @FXML ChoiceBox<String> accountChoiceBox;

    @FXML
    private void initialize() {
        transactionButtons = List.of(allButton, incomesButton, expensesButton);
        dateButtons = List.of(dayButton, weekButton, monthButton);
        accountChoiceBox.setValue("All accounts");
    }


    public void setModel(Model model) {
        this.model = model;
        dataManager = model.getDataManager();
        dataFilterManager = new DataFilterManager(dataManager);
        loadAccountNames();
        accountChoiceBox.valueProperty().addListener((_, _, newValue) -> {
            dataFilterManager.setTransactionAccount(newValue);
            renderTable();
        });
    }

    private HBox createTableRow(Transaction transaction) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        LocalDate date = transaction.getDate();
        String category = transaction.getCategory();
        String transactionAmount = String.format("%.2f", transaction.getAmount()) + " €";

        Label dateLabel = new Label(date.format(formatter));
        dateLabel.setPrefWidth(100);
        Label amountLabel = new Label(transactionAmount);
        amountLabel.setPrefWidth(100);
        Label categoryLabel = new Label(category);
        categoryLabel.setPrefWidth(150);
        Label fromToLabel = new Label();
        fromToLabel.setPrefWidth(290);
        Button deleteTransactionButton = new Button("x");
        deleteTransactionButton.getStyleClass().add("delete-transaction-button");
        deleteTransactionButton.setVisible(false);
        deleteTransactionButton.setManaged(false);

        HBox tableRow = new HBox(dateLabel, amountLabel, categoryLabel, fromToLabel, deleteTransactionButton);
        tableRow.setPadding(new Insets(0,10,0,10));
        tableRow.setPrefHeight(20);
        tableRow.setMinHeight(20);
        tableRow.setOnMouseEntered(_-> {
            fromToLabel.setPrefWidth(270);
            deleteTransactionButton.setVisible(true);
            deleteTransactionButton.setManaged(true);
        });
        tableRow.setOnMouseExited(_-> {
            fromToLabel.setPrefWidth(290);
            deleteTransactionButton.setVisible(false);
            deleteTransactionButton.setManaged(false);
        });

        if (transaction instanceof Expense) {
            tableRow.getStyleClass().add("expense-row");
            fromToLabel.setText(((Expense) transaction).getChargedFrom());
            deleteTransactionButton.getStyleClass().add("delete-expense");
            deleteTransactionButton.setOnAction(_-> {
                dataManager.deleteExpense(transaction.getId());
                loadAccountNames();
                updateChoiceBox();
            });
        } else {
            tableRow.getStyleClass().add("income-row");
            fromToLabel.setText(((Income) transaction).getDepositTo());
            deleteTransactionButton.getStyleClass().add("delete-income");
            deleteTransactionButton.setOnAction(_-> {
                dataManager.deleteIncome(transaction.getId());
                loadAccountNames();
                updateChoiceBox();
            });
        }

        return tableRow;
    }

    public void renderTable() {
        System.out.println("smth");
        ArrayList<Transaction> transactions = dataFilterManager.getFilteredTransactions();
        System.out.println("smth2");
        tableContainer.getChildren().clear();

        for (Transaction transaction : transactions) {
            tableContainer.getChildren().add(createTableRow(transaction));
        }

        balanceLabel.setText(String.format("%.2f", dataFilterManager.calculateBalance(transactions)) + " €");

    }

    @FXML
    private void showExpenses() {
        dataFilterManager.setTransactionType("expense");
        setActiveButton(expensesButton, transactionButtons);
        renderTable();
    }

    @FXML
    private void showIncomes() {
        dataFilterManager.setTransactionType("income");
        setActiveButton(incomesButton, transactionButtons);
        renderTable();
    }

    @FXML
    private void showAllTransactions() {
        dataFilterManager.setTransactionType("all");
        setActiveButton(allButton, transactionButtons);
        renderTable();
    }

    @FXML
    private void onTodayClick() {
        dataFilterManager.setStartDate(LocalDate.now());
        setActiveButton(dayButton, dateButtons);
        renderTable();
    }

    @FXML
    private void onWeekClick() {
        dataFilterManager.setStartDate(LocalDate.now().minusDays(6));
        setActiveButton(weekButton, dateButtons);
        renderTable();
    }

    @FXML
    private void onMonthClick() {
        dataFilterManager.setStartDate(LocalDate.now().withDayOfMonth(1));
        setActiveButton(monthButton, dateButtons);
        renderTable();
    }

    @FXML
    private void onPickDateClick() {
        LocalDate startDate = fromDatePicker.getValue() != null ? fromDatePicker.getValue() : LocalDate.MIN;
        LocalDate endDate = toDatePicker.getValue() != null ? toDatePicker.getValue() : LocalDate.now();

        dataFilterManager.setStartDate(startDate);
        dataFilterManager.setEndDate(endDate);

        setActiveButton(pickDateButton, dateButtons);
        pickDateButton.getStyleClass().remove("is-active");

        renderTable();
    }

    @FXML
    private void onDateHeaderButtonClick() {
        if (dataFilterManager.getSortOption() == DataFilterManager.SortOption.DATE_DESC) {
            dataFilterManager.setSortOption(DataFilterManager.SortOption.DATE_ASC);
        } else {
            dataFilterManager.setSortOption(DataFilterManager.SortOption.DATE_DESC);
        }
        renderTable();
    }

    @FXML
    private void onAmountHeaderButtonClick() {
        if (dataFilterManager.getSortOption() == DataFilterManager.SortOption.AMOUNT_ASC) {
            dataFilterManager.setSortOption(DataFilterManager.SortOption.AMOUNT_DESC);
        } else {
            dataFilterManager.setSortOption(DataFilterManager.SortOption.AMOUNT_ASC);
        }
        renderTable();
    }

    @FXML
    private void onCategoryHeaderButtonClick() {
        if (dataFilterManager.getSortOption() == DataFilterManager.SortOption.CATEGORY_ASC) {
            dataFilterManager.setSortOption(DataFilterManager.SortOption.CATEGORY_DESC);
        } else {
            dataFilterManager.setSortOption(DataFilterManager.SortOption.CATEGORY_ASC);
        }
        renderTable();
    }


    private void setActiveButton(Button button, List<Button> buttonList) {
        for (Button btn : buttonList) {
            btn.getStyleClass().remove("is-active");
        }
        button.getStyleClass().add("is-active");
    }

    @FXML
    private void goToMainScene() {
        model.setCurrentView(Model.View.MAIN);
    }

    public void updateChoiceBox() {
        String currentValue = accountChoiceBox.getValue();
        System.out.println(currentValue);
        TreeSet<String> choices = new TreeSet<>(accountNames);
        choices.add("All accounts");
        accountChoiceBox.getItems().clear();
        accountChoiceBox.getItems().addAll(choices);

        if (dataFilterManager != null) {
            dataFilterManager.setTransactionAccount(currentValue);
            accountChoiceBox.setValue(currentValue);
        }
    }

    private void loadAccountNames() {
        accountNames = dataManager.getAccountNames();
    }
}

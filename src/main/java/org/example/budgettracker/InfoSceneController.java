package org.example.budgettracker;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class InfoSceneController {
    private Model model;
    private DataFilterManager dataFilterManager;
    private List<Button> transactionButtons;
    private List<Button> dateButtons;


    @FXML
    VBox tableContainer;
    @FXML
    Button allButton;
    @FXML
    Button expensesButton;
    @FXML
    Button incomesButton;
    @FXML
    Button dayButton;
    @FXML
    Button weekButton;
    @FXML
    Button monthButton;
    @FXML
    Button pickDateButton;
    @FXML
    DatePicker fromDatePicker;
    @FXML
    DatePicker toDatePicker;
    @FXML
    Label balanceLabel;

    @FXML
    private void initialize() {
        transactionButtons = List.of(allButton, incomesButton, expensesButton);
        dateButtons = List.of(dayButton, weekButton, monthButton);
    }


    public void setModel(Model model) {
        this.model = model;
        dataFilterManager = new DataFilterManager(model.getDataManager());
    }

    private HBox createTableRow(LocalDate date, String amount, String category, String fromTo) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        Label dateLabel = new Label(date.format(formatter));
        dateLabel.setPrefWidth(100);
        Label amountLabel = new Label(amount);
        amountLabel.setPrefWidth(100);
        Label categoryLabel = new Label(category);
        categoryLabel.setPrefWidth(150);
        Label fromToLabel = new Label(fromTo);
        fromToLabel.setPrefWidth(150);
        HBox tableRow = new HBox(dateLabel, amountLabel, categoryLabel, fromToLabel);
        tableRow.setPadding(new Insets(0,0,0,20));
        tableRow.setPrefHeight(20);
        tableRow.setMinHeight(20);
        return tableRow;
    }

    public void renderTable() {
        ArrayList<Transaction> transactions = dataFilterManager.getFilteredTransactions();
        tableContainer.getChildren().clear();

        for (Transaction transaction : transactions) {
            String transactionAmount = String.format("%.2f", transaction.getAmount()) + " €";
            HBox tableRow;

            if (transaction instanceof Expense) {
                tableRow = createTableRow(transaction.getDate(), transactionAmount, transaction.getCategory(), ((Expense) transaction).getChargedFrom());
                tableRow.getStyleClass().add("expense-row");
            } else {
                tableRow = createTableRow(transaction.getDate(), transactionAmount, transaction.getCategory(), ((Income) transaction).getDepositTo());
                tableRow.getStyleClass().add("income-row");
            }
            tableContainer.getChildren().add(tableRow);
        }

        balanceLabel.setText(String.valueOf(dataFilterManager.calculateBalance(transactions)));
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


}

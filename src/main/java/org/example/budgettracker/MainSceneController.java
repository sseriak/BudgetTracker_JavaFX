package org.example.budgettracker;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;


public class MainSceneController {
    private Model model;
    private DataManager dataManager;
    private ArrayList<String> accountNames;
    private ArrayList<Account> accounts;
    private ArrayList<String> expenseCategoryNames;

    private final ChoiceBox<String> depositToChoiceBox = new ChoiceBox<>();
    private final ChoiceBox<String> categoryChoiceBox = new ChoiceBox<>();
    private final ChoiceBox<String> chargedFromChoiceBox = new ChoiceBox<>();

    public void setModel(Model model) {
        this.model = model;
        dataManager = model.getDataManager();
        loadAccounts();
        loadAccountNames();
        loadExpenseCategoryNames();
    }

    @FXML
    StackPane mainContainer;
    @FXML
    Button addIncomeButton;
    @FXML
    Button addExpenseButton;

    @FXML
    private void goToSetupScene() {
        model.setCurrentView(Model.View.SETUP);
    }
    @FXML
    private void goToInfoScene() {
        model.setCurrentView(Model.View.INFO);
    }

    @FXML
    private void initialize() {
        renderOverlay();
    }

    private void loadAccounts() {
        accounts = dataManager.getAccounts();
    }

    private void loadAccountNames() {
        accountNames = dataManager.getAccountNames();
    }

    private void loadExpenseCategoryNames() {
        expenseCategoryNames = dataManager.getExpenseCategoryNames();
    }


    private void renderOverlay() {
        Rectangle overlay = new Rectangle();
        overlay.setFill(Color.rgb(45, 40, 62, 0.7));
        overlay.setVisible(false);

        Button closeIncomePopup = new Button("x");

        HBox topContainer = new HBox(closeIncomePopup);
        topContainer.setAlignment(Pos.CENTER_RIGHT);

        VBox incomeInputsContainer = createIncomeInputs();
        VBox expenseInputsContainer = createExpenseInputs();
        VBox popup = new VBox(topContainer, incomeInputsContainer, expenseInputsContainer);

        popup.setMaxHeight(100);
        popup.setAlignment(Pos.CENTER);
        popup.setStyle("-fx-background-color: transparent");
        popup.setVisible(false);

        mainContainer.getChildren().addAll(overlay, popup);
        overlay.widthProperty().bind(mainContainer.widthProperty());
        overlay.heightProperty().bind(mainContainer.heightProperty());

        addIncomeButton.setOnAction(_ -> {
            loadAccountNames();
            updateChoiceBox(depositToChoiceBox, accountNames);
            overlay.setVisible(true);
            popup.setVisible(true);
            expenseInputsContainer.setVisible(false);
            expenseInputsContainer.setManaged(false);
            incomeInputsContainer.setVisible(true);
            incomeInputsContainer.setManaged(true);
        });

        addExpenseButton.setOnAction(_ -> {
            loadExpenseCategoryNames();
            loadAccountNames();
            updateChoiceBox(chargedFromChoiceBox, accountNames);
            updateChoiceBox(categoryChoiceBox, expenseCategoryNames);
            overlay.setVisible(true);
            popup.setVisible(true);
            incomeInputsContainer.setVisible(false);
            incomeInputsContainer.setManaged(false);
            expenseInputsContainer.setVisible(true);
            expenseInputsContainer.setManaged(true);
        });

        closeIncomePopup.setOnAction(_ -> {
            overlay.setVisible(false);
            popup.setVisible(false);
            incomeInputsContainer.setVisible(false);
            incomeInputsContainer.setManaged(false);
            expenseInputsContainer.setVisible(false);
            expenseInputsContainer.setManaged(false);
        });
    }

    private VBox createIncomeInputs() {
        Label amountLabel = new Label("Amount");
        Label dateLabel = new Label("Date");
        Label sourceLabel = new Label("Source of income");
        Label depositLabel = new Label("Deposit to");

        HBox labelContainer = new HBox(amountLabel, dateLabel, sourceLabel, depositLabel);

        TextField incomeAmount = new TextField();
        incomeAmount.setPromptText("amount");
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("date");

        ChoiceBox<String> sourceOfIncome = new ChoiceBox<>();
        sourceOfIncome.getItems().addAll(
                "Salary", "Business", "Social benefits", "Deposit", "Stocks and bonds", "Other"
        );
        sourceOfIncome.setValue("Salary");
        Button saveNewIncomeButton = new Button("+");

        HBox inputsContainer = new HBox(incomeAmount, datePicker, sourceOfIncome, depositToChoiceBox, saveNewIncomeButton);

        VBox bottomContainer = new VBox(labelContainer, inputsContainer);
        bottomContainer.setPrefSize(200, 50);
        bottomContainer.setStyle("-fx-background-color: grey");

        saveNewIncomeButton.setOnAction(_ -> {
            if (incomeAmount.getText().isBlank() || datePicker.getValue() == null) return;
            dataManager.addIncome(new Income(
                    Double.parseDouble(incomeAmount.getText()),
                    datePicker.getValue(),
                    false,
                    sourceOfIncome.getValue(),
                    depositToChoiceBox.getValue()
            ));

            loadAccounts();
            for (Account account : accounts) {
                if (account.getName().equals(depositToChoiceBox.getValue())) {
                    account.add(Double.parseDouble(incomeAmount.getText()));
                    dataManager.saveAccounts();
                    break;
                }
            }

            incomeAmount.clear();
            datePicker.setValue(null);

        });

        return bottomContainer;
    }

    private VBox createExpenseInputs() {
        Label amountLabel = new Label("Amount");
        Label dateLabel = new Label("Date");
        Label categoryLabel = new Label("Category");
        Label chargedFromLabel = new Label("Charged from");
        Label regularityLabel = new Label("Regularity");

        HBox labelContainer = new HBox(amountLabel, dateLabel, categoryLabel, chargedFromLabel, regularityLabel);

        TextField expenseAmount = new TextField();
        expenseAmount.setPromptText("amount");
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("date");

        ChoiceBox<String> regularityChoiceBox = new ChoiceBox<>();
        regularityChoiceBox.getItems().addAll("Regular", "Irregular");
        regularityChoiceBox.setValue("Regular");

        Button saveNewExpenseButton = new Button("+");

        HBox inputsContainer = new HBox(expenseAmount, datePicker, categoryChoiceBox, chargedFromChoiceBox, regularityChoiceBox, saveNewExpenseButton);

        VBox bottomContainer = new VBox(labelContainer, inputsContainer);
        bottomContainer.setPrefSize(200, 50);
        bottomContainer.setStyle("-fx-background-color: grey");

        saveNewExpenseButton.setOnAction(_ -> {
            if (expenseAmount.getText().isBlank() || datePicker.getValue() == null) return;
            boolean isExpenseRegular = regularityChoiceBox.getValue().equals("Regular");
            dataManager.addExpense(new Expense(
                    Double.parseDouble(expenseAmount.getText()),
                    datePicker.getValue(),
                    isExpenseRegular,
                    categoryChoiceBox.getValue(),
                    chargedFromChoiceBox.getValue()

            ));

            loadAccounts();
            for (Account account : accounts) {
                if (account.getName().equals(chargedFromChoiceBox.getValue())) {
                    account.charge(Double.parseDouble(expenseAmount.getText()));
                    dataManager.saveAccounts();
                    break;
                }
            }

            expenseAmount.clear();
            datePicker.setValue(null);
        });

        return bottomContainer;
    }

    private void updateChoiceBox(ChoiceBox<String> choiceBox, ArrayList<String> choices) {
        choiceBox.getItems().addAll(choices);
        choiceBox.setValue(choices.getFirst());
    }

}
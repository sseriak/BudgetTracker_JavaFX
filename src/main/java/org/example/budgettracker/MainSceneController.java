package org.example.budgettracker;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

import java.time.LocalDate;
import java.util.*;


public class MainSceneController {
    private Model model;
    private DataManager dataManager;
    private DataFilterManager dataFilterManager;
    private TreeSet<String> accountNames;
    private TreeSet<Account> accounts;
    private TreeSet<String> expenseCategoryNames;
    private List<Button> dateButtons;

    private final ChoiceBox<String> depositToChoiceBox = new ChoiceBox<>();
    private final ChoiceBox<String> categoryChoiceBox = new ChoiceBox<>();
    private final ChoiceBox<String> chargedFromChoiceBox = new ChoiceBox<>();

    @FXML
    private void initialize() {
        renderOverlay();
        dateButtons = List.of(weekButton, monthButton);
    }

    public void setModel(Model model) {
        this.model = model;
        dataManager = model.getDataManager();
        dataFilterManager = new DataFilterManager(model.getDataManager());
        loadAccounts();
        loadAccountNames();
        loadExpenseCategoryNames();
        renderAccountList();
    }

    @FXML StackPane mainContainer, chartContainer;
    @FXML Button addExpenseButton, addIncomeButton, weekButton, monthButton, pickDateButton;
    @FXML DatePicker fromDatePicker, toDatePicker;
    @FXML VBox accountContainer;


    @FXML
    private void goToSetupScene() {
        model.setCurrentView(Model.View.SETUP);
    }
    @FXML
    private void goToInfoScene() {
        model.setCurrentView(Model.View.INFO);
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

    public void renderChart() {
        dataFilterManager.setTransactionType("expense");
        ArrayList<Transaction> expenses =  dataFilterManager.getFilteredTransactions();
        chartContainer.getChildren().clear();
        chartContainer.getChildren().add(createExpensesChart(expenses));
        chartContainer.setAlignment(Pos.TOP_LEFT);
    }

    private HBox createExpensesChart(ArrayList<Transaction> expenses) {
        Map<String, Double> categorySum = new HashMap<>();
        double totalSum = 0.0;
        double chartWidth = 300;
        double chartHeight = 300;

        // group categories and calculating sum
        for (Transaction expense : expenses) {
            categorySum.merge(expense.getCategory(), expense.getAmount(), Double::sum);
            totalSum += expense.getAmount();
        }

        // create data
        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();
        for (Map.Entry<String, Double> entry : categorySum.entrySet()) {
            pieChartData.add(new PieChart.Data(entry.getKey(), -entry.getValue()));
        }

        // create PieChart
        PieChart pieChart = new PieChart(pieChartData);
        pieChart.setLabelsVisible(false);
        pieChart.setLegendVisible(false);
        pieChart.setStartAngle(90);
        pieChart.setPrefSize(chartWidth,chartHeight);

        // Category colors
        String[] colors = {
                "#FF6B6B", // Коралл
                "#4ECDC4", // Мята
                "#556270", // Серо-синий
                "#C7F464", // Лайм
                "#1ABC9C", // Бирюзовый
                "#9B59B6", // Фиолет
                "#F39C12", // Оранжевый
                "#E74C3C", // Розово-красный
                "#34495E", // Тёмно-синий
                "#3498DB", // Голубой
                "#95A5A6", // Тёплый серый
                "#2ECC71", // Зелёный
                "#D9B44A", // Песочный
                "#B39CD0", // Лавандовый
                "#7BA23F", // Болотный
                "#FF847C", // Светлый коралл
                "#2A9D8F", // Сине-зелёный
                "#FFBE76", // Персиковый
                "#BDC3C7", // Холодный серый
                "#6C5B7B"  // Индиго
        };;

        // create inner circle to make a donut
        Circle innerCircle = new Circle(chartWidth / 2, chartHeight / 2, 80);
        innerCircle.setFill(Color.web("#F8F9FA"));

        Label totalLabel = new Label(String.format("%.2f €", totalSum));
        totalLabel.getStyleClass().add("total-sum");
        double totalLabelWidth = chartWidth / 2;
        double totalLabelHeight = chartHeight / 4;
        totalLabel.setPrefWidth(totalLabelWidth);
        totalLabel.setPrefHeight(totalLabelHeight);
        totalLabel.setAlignment(Pos.CENTER);

        Pane chartPane = new Pane(pieChart, innerCircle, totalLabel);
        chartPane.setPrefSize(chartWidth, chartHeight);

        totalLabel.setLayoutX(chartWidth / 2 - totalLabelWidth / 2);
        System.out.println(chartWidth / 2);
        System.out.println(totalLabelWidth / 2);
        totalLabel.setLayoutY(chartHeight / 2 - totalLabelHeight / 2);

        for (int i = 0; i < pieChartData.size(); i++) {
            PieChart.Data data = pieChartData.get(i);
            data.getNode().setStyle("-fx-pie-color: " + colors[i % colors.length] + ";");
        }

        VBox legend = createCustomLegend(pieChartData, colors);
        HBox chartWithLegend = new HBox(0, chartPane, legend);
        chartWithLegend.getStyleClass().add("chart-container");
        chartWithLegend.setAlignment(Pos.TOP_LEFT);

        return chartWithLegend;
    }

    private VBox createCustomLegend(ObservableList<PieChart.Data> pieChartData, String[] colors) {
        VBox legendBox = new VBox(5);
        legendBox.setPadding(new Insets(5,0,5,0));
        legendBox.setAlignment(Pos.CENTER);

        for (int i = 0; i < pieChartData.size(); i++) {
            PieChart.Data data = pieChartData.get(i);
            String color = colors[i % colors.length];

            Circle colorCircle = new Circle(5, Color.web(color));
            String text = String.format("%s: %.2f €", data.getName(), data.getPieValue());
            System.out.println(text);
            Label label = new Label(text);
            label.getStyleClass().add("legend-label");

            HBox legendItem = new HBox(5, colorCircle, label);
            legendItem.setAlignment(Pos.CENTER_LEFT);

            legendBox.getChildren().add(legendItem);
            legendBox.getStyleClass().add("legend-container");
        }

        return legendBox;
    }

    private void renderOverlay() {
        Rectangle overlay = new Rectangle();
        overlay.setFill(Color.rgb(255, 255, 255, 0.8));
        overlay.setVisible(false);

        Button closePopup = new Button("x");
        closePopup.getStyleClass().add("close-popup-button");

        HBox topContainer = new HBox(closePopup);
        topContainer.setAlignment(Pos.TOP_RIGHT);
        topContainer.getStyleClass().add("overlay-top-container");
        VBox.setMargin(topContainer, new Insets(0,0,5,0));

        VBox incomeInputsContainer = createIncomeInputs();
        VBox expenseInputsContainer = createExpenseInputs();
        VBox popup = new VBox(topContainer, incomeInputsContainer, expenseInputsContainer);

        popup.setMaxHeight(100);
        popup.setMaxWidth(640);
        popup.setAlignment(Pos.TOP_CENTER);
        popup.getStyleClass().add("popup-container");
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

        overlay.setOnMouseClicked(_-> {
            closePopup(overlay, popup, incomeInputsContainer, expenseInputsContainer);
        });

        closePopup.setOnAction(_ -> {
            closePopup(overlay, popup, incomeInputsContainer, expenseInputsContainer);
        });
    }

    private VBox createIncomeInputs() {
        Label amountLabel = new Label("Amount:");
        amountLabel.getStyleClass().add("income-amount-label");
        Label dateLabel = new Label("Date:");
        dateLabel.getStyleClass().add("income-date-label");
        Label sourceLabel = new Label("Source of income:");
        sourceLabel.getStyleClass().add("income-source-label");
        Label depositLabel = new Label("Deposit to:");
        depositLabel.getStyleClass().add("income-deposit-label");

        HBox labelContainer = new HBox(amountLabel, dateLabel, sourceLabel, depositLabel);
        labelContainer.setAlignment(Pos.TOP_LEFT);

        VBox.setMargin(labelContainer, new Insets(0,0,10,0));

        TextField incomeAmount = new TextField();
        incomeAmount.setPromptText("amount");
        incomeAmount.getStyleClass().add("income-amount-input");
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("date");
        datePicker.getStyleClass().add("income-date-picker");

        ChoiceBox<String> sourceOfIncome = new ChoiceBox<>();
        sourceOfIncome.getStyleClass().add("income-choice-box");
        depositToChoiceBox.getStyleClass().add("deposit-choice-box");
        sourceOfIncome.getItems().addAll(
                "Salary", "Business", "Social benefits", "Deposit", "Stocks and bonds", "Other"
        );
        sourceOfIncome.setValue("Salary");
        Button saveNewIncomeButton = new Button("+");
        saveNewIncomeButton.getStyleClass().add("add-transaction-button");

        HBox inputsContainer = new HBox(incomeAmount, datePicker, sourceOfIncome, depositToChoiceBox, saveNewIncomeButton);
        HBox.setMargin(depositToChoiceBox, new Insets(0,10,0,0));
        inputsContainer.setAlignment(Pos.BOTTOM_LEFT);

        VBox bottomContainer = new VBox(labelContainer, inputsContainer);
        bottomContainer.setPrefSize(200, 50);
        bottomContainer.getStyleClass().add("transaction-container");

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
        Label amountLabel = new Label("Amount:");
        amountLabel.getStyleClass().add("expense-amount-label");
        Label dateLabel = new Label("Date:");
        dateLabel.getStyleClass().add("expense-date-label");
        Label categoryLabel = new Label("Category:");
        categoryLabel.getStyleClass().add("expense-category-label");
        Label chargedFromLabel = new Label("Charged from:");
        chargedFromLabel.getStyleClass().add("expense-charged-label");
        Label regularityLabel = new Label("Regularity:");
        regularityLabel.getStyleClass().add("expense-regularity-label");

        HBox labelContainer = new HBox(amountLabel, dateLabel, categoryLabel, chargedFromLabel, regularityLabel);
        labelContainer.setAlignment(Pos.TOP_LEFT);
        VBox.setMargin(labelContainer, new Insets(0,0,10,0));

        TextField expenseAmount = new TextField();
        expenseAmount.setPromptText("amount");
        expenseAmount.getStyleClass().add("expense-amount-input");
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("date");
        datePicker.getStyleClass().add("expense-date-picker");

        ChoiceBox<String> regularityChoiceBox = new ChoiceBox<>();
        regularityChoiceBox.getStyleClass().add("expense-regularity-choice-box");
        regularityChoiceBox.getItems().addAll("Regular", "Irregular");
        regularityChoiceBox.setValue("Regular");
        categoryChoiceBox.getStyleClass().add("expense-category-choice-box");
        chargedFromChoiceBox.getStyleClass().add("expense-charged-choice-box");

        Button saveNewExpenseButton = new Button("+");
        saveNewExpenseButton.getStyleClass().add("add-transaction-button");

        HBox inputsContainer = new HBox(expenseAmount, datePicker, categoryChoiceBox, chargedFromChoiceBox, regularityChoiceBox, saveNewExpenseButton);
        HBox.setMargin(regularityChoiceBox, new Insets(0,10,0,0));

        VBox bottomContainer = new VBox(labelContainer, inputsContainer);
        bottomContainer.setPrefSize(200, 50);
        bottomContainer.getStyleClass().add("transaction-container");

        saveNewExpenseButton.setOnAction(_ -> {
            if (expenseAmount.getText().isBlank() || datePicker.getValue() == null) return;
            boolean isExpenseRegular = regularityChoiceBox.getValue().equals("Regular");
            dataManager.addExpense(new Expense(
                    Double.parseDouble(expenseAmount.getText()) * -1,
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

    private HBox createAccountRow(Account account, double maxAmount) {
        HBox row = new HBox(5);
        row.setAlignment(Pos.CENTER_LEFT);

        Label accountName = new Label(account.getName()+":");
        accountName.setMinWidth(80);
        accountName.getStyleClass().add("account-name-label");

        double barMaxWidth = 140;
        double fraction = maxAmount > 0 ? account.getCurrentAmount() / maxAmount : 0;
        double barWidth = fraction * barMaxWidth;

        Region bar = new Region();
        bar.setMaxWidth(barWidth);
        bar.getStyleClass().add("account-bar");

        Label accountAmount = new Label(String.format("%.0f €", account.getCurrentAmount()));
        accountAmount.getStyleClass().add("account-amount-label");

        StackPane barContainer = new StackPane();
        barContainer.setPrefWidth(barMaxWidth);
        bar.getStyleClass().add("account-bar-container");
        barContainer.getChildren().addAll(bar, accountAmount);
        barContainer.setAlignment(Pos.CENTER_LEFT);

        row.getChildren().addAll(accountName, barContainer);

        return row;
    }

    public void renderAccountList() {
        loadAccounts();
        accountContainer.getChildren().clear();
//        double maxAmount = getMaxAccountAmount(accounts);
        double totalAmount = getTotalAmount(accounts);

        for (Account account : accounts) {
            HBox row = createAccountRow(account, totalAmount);
            VBox.setMargin(row, new Insets(0,0,10,0));
            accountContainer.getChildren().add(row);
        }

        Label totalLabelName = new Label("Total:");
        totalLabelName.setMinWidth(85);
        totalLabelName.getStyleClass().add("total-label-name");

        Label totalLabelAmount = new Label(String.format("%.0f €", totalAmount));
        totalLabelAmount.setMinWidth(140);
        totalLabelAmount.getStyleClass().add("total-label-amount");

        HBox totalRow = new HBox(totalLabelName, totalLabelAmount);
        accountContainer.getChildren().add(totalRow);
    }

    private double getMaxAccountAmount(TreeSet<Account> accounts) {
        return accounts.stream()
                .mapToDouble(Account::getCurrentAmount)
                .max()
                .orElse(0);
    }

    private double getTotalAmount(TreeSet<Account> accounts) {
        return accounts.stream()
                .mapToDouble(Account::getCurrentAmount)
                .sum();
    }

    private void closePopup(Rectangle overlay, VBox popup, VBox incomeInputsContainer, VBox expenseInputsContainer) {
        overlay.setVisible(false);
        popup.setVisible(false);
        incomeInputsContainer.setVisible(false);
        incomeInputsContainer.setManaged(false);
        expenseInputsContainer.setVisible(false);
        expenseInputsContainer.setManaged(false);
    }

    private void updateChoiceBox(ChoiceBox<String> choiceBox, TreeSet<String> choices) {
        choiceBox.getItems().clear();
        choiceBox.getItems().addAll(choices);
        choiceBox.setValue(choices.getFirst());
    }

    @FXML
    private void onWeekClick() {
        dataFilterManager.setStartDate(LocalDate.now().minusDays(6));
        setActiveButton(weekButton, dateButtons);
        renderChart();
    }

    @FXML
    private void onMonthClick() {
        dataFilterManager.setStartDate(LocalDate.now().withDayOfMonth(1));
        setActiveButton(monthButton, dateButtons);
        renderChart();
    }

    @FXML
    private void onPickDateClick() {
        LocalDate startDate = fromDatePicker.getValue() != null ? fromDatePicker.getValue() : LocalDate.MIN;
        LocalDate endDate = toDatePicker.getValue() != null ? toDatePicker.getValue() : LocalDate.now();

        dataFilterManager.setStartDate(startDate);
        dataFilterManager.setEndDate(endDate);

        setActiveButton(pickDateButton, dateButtons);
        pickDateButton.getStyleClass().remove("is-active");

        renderChart();
    }
//
    private void setActiveButton(Button button, List<Button> buttonList) {
        for (Button btn : buttonList) {
            btn.getStyleClass().remove("is-active");
        }
        button.getStyleClass().add("is-active");
    }

}
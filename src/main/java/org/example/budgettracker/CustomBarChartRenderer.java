package org.example.budgettracker;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.time.Month;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

public class CustomBarChartRenderer {

    public void drawChart(HBox container, ArrayList<Expense> expenses, int selectedYear, Color color1, Color color2) {
        container.getChildren().clear();
        container.setSpacing(10);
        container.setAlignment(Pos.BOTTOM_CENTER);

        HashMap<Month, double[]> monthlyData = new HashMap<>();

        for (Expense expense : expenses) {
            if (expense.getDate().getYear() == selectedYear) {
                System.out.println("check");
                Month month = expense.getDate().getMonth();
                monthlyData.putIfAbsent(month, new double[2]);
                if (expense.isRegular()) {
                    monthlyData.get(month)[0] += -expense.getAmount();
                    System.out.println(monthlyData.get(month)[0]);
                } else {
                    monthlyData.get(month)[1] += -expense.getAmount();
                }
            }
        }

        double maxTotal = monthlyData.values().stream()
                .mapToDouble(arr -> arr[0] + arr[1])
                .max().orElse(1);

        for (Month month : Month.values()) {
            double[] values = monthlyData.getOrDefault(month, new double[]{0.0, 0.0});
            double regular = values[0];
            double irregular = values[1];
            double total = regular + irregular;

            VBox bar = new VBox(2);
            bar.setAlignment(Pos.BOTTOM_CENTER);

            Label totalLabel = new Label(String.format("%.0f", total));
            totalLabel.getStyleClass().add("custom-bar-chart-total-label");

            StackPane irregularBar = createBarSegment(irregular, maxTotal, color1);
            StackPane regularBar = createBarSegment(regular, maxTotal, color2);

            Label monthLabel = new Label(month.getDisplayName(TextStyle.SHORT, Locale.getDefault()));
            monthLabel.getStyleClass().add("custom-bar-chart-month-label");

            bar.getChildren().addAll(totalLabel, irregularBar, regularBar, monthLabel);
            container.getChildren().add(bar);
        }

    }

    private StackPane createBarSegment(double value, double maxTotal, Color color) {
        double height = maxTotal > 0 ? 190 * value / maxTotal : 0;

        Rectangle rectangle = new Rectangle(40, height);
        rectangle.setFill(color);
        rectangle.setArcWidth(5);
        rectangle.setArcHeight(5);

        Label label = new Label(String.format("%.0f", value));
        label.getStyleClass().add("custom-bar-chart-label");

        StackPane pane = new StackPane(rectangle, label);
        pane.setAlignment(Pos.CENTER);
        return pane;
    }

    public HBox createLegend(Color color1, Color color2) {
        Rectangle rec1 = new Rectangle(10,10);
        rec1.setFill(color1);
        Rectangle rec2 = new Rectangle(10,10);
        rec2.setFill(color2);
        Label label1 = new Label("irregular");
        label1.getStyleClass().add("legend-label");
        Label label2 = new Label("regular");
        label2.getStyleClass().add("legend-label");

        HBox legend = new HBox(rec1, label1, rec2, label2);
        legend.setAlignment(Pos.CENTER);
        HBox.setMargin(rec1, new Insets(0,5,0,0));
        HBox.setMargin(label1, new Insets(0,15,0,0));
        HBox.setMargin(rec2, new Insets(0,5,0,0));

        return legend;
    }
}

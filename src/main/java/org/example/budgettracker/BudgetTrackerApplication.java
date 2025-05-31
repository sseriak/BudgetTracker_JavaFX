package org.example.budgettracker;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.IOException;

public class BudgetTrackerApplication extends Application {
    private Parent viewMain;
    private Parent viewInfo;
    private Parent viewSetup;


    @Override
    public void start(Stage stage) throws IOException {
        Model model = new Model();

        FXMLLoader mainLoader = new FXMLLoader(BudgetTrackerApplication.class.getResource("main-view.fxml"));
        viewMain = mainLoader.load();
        MainSceneController mainSceneController = mainLoader.getController();
        mainSceneController.setModel(model);

        FXMLLoader infoLoader = new FXMLLoader(BudgetTrackerApplication.class.getResource("info-view.fxml"));
        viewInfo = infoLoader.load();
        InfoSceneController infoSceneController = infoLoader.getController();
        infoSceneController.setModel(model);

        FXMLLoader setupLoader = new FXMLLoader(BudgetTrackerApplication.class.getResource("setup-view.fxml"));
        viewSetup = setupLoader.load();
        SetupSceneController setupSceneController = setupLoader.getController();
        setupSceneController.setModel(model);

        // create scene with initial (default) view:
        Scene scene = new Scene(viewFromModel(model.getCurrentView()), 720, 480);


        // change view when model property changes:
        model.currentViewProperty().addListener((_, _, newView) -> {
            if (newView == Model.View.MAIN) {
                mainSceneController.renderCurrentView();
            }
            if (newView == Model.View.SETUP) {
                setupSceneController.renderAccountsList();
                setupSceneController.renderExpenseCategoriesList();
            }
            if (newView == Model.View.INFO) {
                infoSceneController.updateChoiceBox();
                infoSceneController.renderTable();
            }
            scene.setRoot(viewFromModel(newView));
        });

        stage.setResizable(false);
        stage.setTitle("Track your budget");
        stage.setScene(scene);
        mainSceneController.renderCurrentView();

        stage.show();
    }

    private Parent viewFromModel(Model.View view) {
        return switch (view) {
            case MAIN -> viewMain;
            case INFO -> viewInfo;
            case SETUP -> viewSetup;
        };
    }

    public static void main(String[] args) {
        launch();
    }
}
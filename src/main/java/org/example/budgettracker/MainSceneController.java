package org.example.budgettracker;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MainSceneController {
    private Model model;

//    @FXML
//    private Label welcomeText;

    public void setModel(Model model) {
        this.model = model;
    }

    @FXML
    private void goToSetupScene() {
        model.setCurrentView(Model.View.SETUP);
    }

}
package org.example.budgettracker;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

public class Model {

// ------------ VIEW MANAGEMENT ---------------------------------------------------------------------

    public enum View { MAIN, SETUP, INFO }
    private final ObjectProperty<View> currentView = new SimpleObjectProperty<>(View.MAIN);

// ------------ DATA MANAGEMENT ---------------------------------------------------------------------

    private final DataManager dataManager;

    public Model() {
        dataManager = new DataManager();
    }

// ------------ VIEW MANAGEMENT ---------------------------------------------------------------------

    public View getCurrentView() {
        return currentView.get();
    }

    public ObjectProperty<View> currentViewProperty() {
        return currentView;
    }

    public void setCurrentView(View currentView) {
        this.currentView.set(currentView);
    }

// ------------ DATA MANAGEMENT ---------------------------------------------------------------------

    public DataManager getDataManager() {
        return dataManager;
    }








}

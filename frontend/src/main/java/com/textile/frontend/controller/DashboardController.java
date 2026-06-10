package com.textile.frontend.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Label;

import java.io.IOException;

public class DashboardController {
    @FXML private StackPane content;
    @FXML private Label pageTitle;
    @FXML public void initialize() { show("Overview", "Overview"); }
    @FXML private void showOverview() { show("Overview", "Overview"); }
    @FXML private void showOrders() { show("Orders", "Orders"); }
    @FXML private void showInventory() { show("Inventory", "Inventory"); }
    @FXML private void showProduction() { show("Production", "Production"); }
    @FXML private void showWorkers() { show("Workers", "Workers"); }
    @FXML private void showReports() { show("Reports", "Reports"); }
    private void show(String title, String resource) {
        try {
            Parent view = FXMLLoader.load(getClass().getResource("/fxml/" + resource + ".fxml"));
            pageTitle.setText(title); content.getChildren().setAll(view);
        } catch (IOException ex) { pageTitle.setText("Unable to load " + title); }
    }
}

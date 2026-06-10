package com.textile.frontend.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.textile.frontend.api.ApiClient;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class InventoryController {
    @FXML private TableView<JsonNode> table;
    @FXML private Label lowStock;
    @FXML public void initialize() { refresh(); }
    @FXML private void refresh() {
        CompletableFuture.runAsync(() -> {
            try {
                JsonNode all = ApiClient.get().get("/inventory"); JsonNode low = ApiClient.get().get("/inventory/low-stock");
                Platform.runLater(() -> {
                    List<JsonNode> rows = new ArrayList<>();
                    all.elements().forEachRemaining(rows::add);
                    table.setItems(FXCollections.observableArrayList(rows));
                    lowStock.setText(low.size() + " low stock");
                });
            } catch (Exception ignored) {}
        });
    }
}

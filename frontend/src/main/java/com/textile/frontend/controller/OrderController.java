package com.textile.frontend.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.textile.frontend.api.ApiClient;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class OrderController {
    @FXML private TableView<JsonNode> table;
    @FXML private TextField search;
    @FXML public void initialize() { refresh(); }
    @FXML private void refresh() {
        String query = search.getText() == null || search.getText().isBlank() ? "" : "?search=" + search.getText().trim().replace(" ", "%20");
        CompletableFuture.supplyAsync(() -> {
            try { return ApiClient.get().get("/orders" + query); } catch (Exception ex) { throw new RuntimeException(ex); }
        }).thenAccept(data -> Platform.runLater(() -> {
            List<JsonNode> rows = new ArrayList<>();
            data.elements().forEachRemaining(rows::add);
            table.setItems(FXCollections.observableArrayList(rows));
        }));
    }
}

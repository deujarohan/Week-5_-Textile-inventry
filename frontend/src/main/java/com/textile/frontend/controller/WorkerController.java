package com.textile.frontend.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.textile.frontend.api.ApiClient;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class WorkerController {
    @FXML private TableView<JsonNode> table;
    @FXML public void initialize() { refresh(); }
    @FXML private void refresh() { CompletableFuture.runAsync(() -> { try {
        JsonNode data = ApiClient.get().get("/workers");
        List<JsonNode> rows = new ArrayList<>();
        data.elements().forEachRemaining(rows::add);
        Platform.runLater(() -> table.setItems(FXCollections.observableArrayList(rows)));
    } catch (Exception ignored) {} }); }
}

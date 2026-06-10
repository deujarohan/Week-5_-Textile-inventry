package com.textile.frontend.controller;

import com.textile.frontend.api.ApiClient;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.util.concurrent.CompletableFuture;

public class ProductionController {
    @FXML private Label status;
    @FXML private void scheduleSpt() { schedule("/production/schedule/spt", "SPT schedule applied"); }
    @FXML private void scheduleEdd() { schedule("/production/schedule/edd", "EDD schedule applied"); }
    private void schedule(String path, String message) {
        CompletableFuture.runAsync(() -> { try { ApiClient.get().post(path, null); javafx.application.Platform.runLater(() -> status.setText(message)); }
            catch (Exception ex) { javafx.application.Platform.runLater(() -> status.setText("Scheduling failed")); } });
    }
}

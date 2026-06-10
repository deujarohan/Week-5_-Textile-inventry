package com.textile.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Hyperlink;

public class ReportsController {
    @FXML private Hyperlink csv;
    @FXML private Hyperlink excel;
    @FXML private Hyperlink pdf;
    @FXML public void initialize() {
        csv.setText("CSV"); excel.setText("Excel"); pdf.setText("PDF");
    }
}

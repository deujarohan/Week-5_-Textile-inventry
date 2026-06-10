package com.textile.frontend;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TextileDesktopApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Scene scene = new Scene(new FXMLLoader(getClass().getResource("/fxml/Dashboard.fxml")).load(), 1280, 800);
        scene.getStylesheets().add(getClass().getResource("/css/application.css").toExternalForm());
        stage.setTitle("Textile Operations");
        stage.setMinWidth(960); stage.setMinHeight(640); stage.setScene(scene); stage.show();
    }
    public static void main(String[] args) { launch(args); }
}

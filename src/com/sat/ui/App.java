package com.sat.ui;

import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        new LoginController().show(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
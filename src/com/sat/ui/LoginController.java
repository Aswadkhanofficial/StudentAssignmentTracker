package com.sat.ui;

import com.sat.model.Student;
import com.sat.util.InputValidator;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class LoginController {

    // Hardcoded demo student
    private static final Student DEMO_STUDENT =
        new Student("S001", "Muhammad Aswad Khan", "aswad", "1234");

    public void show(Stage stage) {
        stage.setTitle("Student Assignment Tracker — Login");

        Label titleLabel = new Label("Student Assignment Tracker");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Label subLabel = new Label("Please log in to continue");
        subLabel.setFont(Font.font("Arial", 13));

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(280);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(280);

        Label errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");

        Button loginBtn = new Button("Login");
        loginBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-size: 13px;");
        loginBtn.setPrefWidth(280);

        loginBtn.setOnAction(e -> {
            String user = usernameField.getText().trim();
            String pass = passwordField.getText().trim();

            if (!InputValidator.isValidLogin(user, pass)) {
                errorLabel.setText("Username and password cannot be empty.");
                return;
            }

            if (user.equals(DEMO_STUDENT.getUsername()) &&
                pass.equals(DEMO_STUDENT.getPassword())) {
                new MainController(DEMO_STUDENT).show(stage);
            } else {
                errorLabel.setText("Invalid credentials. Try: aswad / 1234");
            }
        });

        VBox root = new VBox(12, titleLabel, subLabel,
                             new Label("Username:"), usernameField,
                             new Label("Password:"), passwordField,
                             errorLabel, loginBtn);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: #f5f5f5;");

        stage.setScene(new Scene(root, 400, 380));
        stage.show();
    }
}
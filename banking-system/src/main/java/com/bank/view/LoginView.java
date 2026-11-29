package com.bank.view;

import com.bank.controller.CustomerController;
import com.bank.model.Customer;
import com.bank.util.DatabaseSetup;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView extends Application {

    private CustomerController controller = new CustomerController();

    @Override
    public void start(Stage stage) {
        DatabaseSetup.createTables();

        Label title = new Label("Bank Login");
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        Button loginButton = new Button("Log in");
        Button registerButton = new Button("Register");
        registerButton.setOnAction(e -> new RegisterView().show());

        loginButton.setOnAction(e -> {
            try {
                Customer c = controller.login(emailField.getText(), passwordField.getText());
                showMessage(Alert.AlertType.INFORMATION, "Welcome, " + c.getName());
            } catch (IllegalArgumentException ex) {
                showMessage(Alert.AlertType.ERROR, ex.getMessage());
            }
        });

        VBox layout = new VBox(10, title, emailField, passwordField, loginButton, registerButton);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        stage.setScene(new Scene(layout, 320, 300));
        stage.setTitle("Banking System");
        stage.show();
    }

    private void showMessage(Alert.AlertType type, String text) {
        new Alert(type, text).showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
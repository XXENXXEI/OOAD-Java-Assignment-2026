package com.bank.view;

import com.bank.controller.CustomerController;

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

public class RegisterView {

    private CustomerController controller = new CustomerController();

    // will open the register window
    public void show() {
        Stage stage = new Stage();

        Label title = new Label("Register a new customer");

        TextField nameField = new TextField();
        nameField.setPromptText("Full name");
        TextField dobField = new TextField();
        dobField.setPromptText("Date of birth (e.g. 2005-03-14)");
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone number");
        TextField addressField = new TextField();
        addressField.setPromptText("Address");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password (at least 6 characters)");

        Button registerButton = new Button("Register");

        registerButton.setOnAction(e -> {
            try {
                controller.register(nameField.getText(), dobField.getText(),
                        emailField.getText(), phoneField.getText(),
                        addressField.getText(), passwordField.getText());
                new Alert(Alert.AlertType.INFORMATION,
                        "Registered! You can now log in.").showAndWait();
                stage.close();
            } catch (IllegalArgumentException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).showAndWait();
            }
        });

        VBox layout = new VBox(10, title, nameField, dobField, emailField,
                               phoneField, addressField, passwordField, registerButton);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        stage.setScene(new Scene(layout, 340, 400));
        stage.setTitle("Register");
        stage.show();
    }
}
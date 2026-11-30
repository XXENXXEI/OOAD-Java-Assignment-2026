package com.bank.view;

import com.bank.controller.AccountController;
import com.bank.model.Customer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class OpenAccountView {

    private AccountController controller = new AccountController();

    // Opens the form. The Runnable is code to run after an account is opened
    // (the dashboard uses it to refresh its table).
    public void show(Customer customer, Runnable onSuccess) {
        Stage stage = new Stage();

        Label title = new Label("Open a new account");

        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("SAVINGS", "INVESTMENT", "CHEQUE");
        typeBox.setValue("SAVINGS");

        TextField numberField = new TextField();
        numberField.setPromptText("Account number (e.g. S100)");
        TextField branchField = new TextField();
        branchField.setPromptText("Bank branch");
        TextField depositField = new TextField();
        depositField.setPromptText("Opening deposit (Investment needs at least 500)");

        // Employer fields: only shown for Cheque accounts
        TextField employerNameField = new TextField();
        employerNameField.setPromptText("Employer name");
        TextField employerNumberField = new TextField();
        employerNumberField.setPromptText("Employer account number");
        TextField employerAddressField = new TextField();
        employerAddressField.setPromptText("Employer address");

        VBox employerBox = new VBox(10, employerNameField, employerNumberField,
                                    employerAddressField);
        employerBox.setVisible(false);
        employerBox.setManaged(false);   // takes no space while hidden

        typeBox.setOnAction(e -> {
            boolean cheque = typeBox.getValue().equals("CHEQUE");
            employerBox.setVisible(cheque);
            employerBox.setManaged(cheque);
            stage.sizeToScene();
        });

        Button openButton = new Button("Open account");
        openButton.setOnAction(e -> {
            try {
                double deposit = Double.parseDouble(depositField.getText());
                controller.openAccount(customer, typeBox.getValue(),
                        numberField.getText(), branchField.getText(), deposit,
                        employerNameField.getText(), employerNumberField.getText(),
                        employerAddressField.getText());
                new Alert(Alert.AlertType.INFORMATION, "Account opened!").showAndWait();
                onSuccess.run();
                stage.close();
            } catch (NumberFormatException ex) {
                new Alert(Alert.AlertType.ERROR,
                        "Opening deposit must be a number").showAndWait();
            } catch (IllegalArgumentException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).showAndWait();
            }
        });

        VBox layout = new VBox(10, title, typeBox, numberField, branchField,
                               depositField, employerBox, openButton);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        stage.setScene(new Scene(layout, 360, 380));
        stage.setTitle("Open Account");
        stage.show();
    }
}
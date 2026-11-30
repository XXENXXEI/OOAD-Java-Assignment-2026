package com.bank.view;

import com.bank.controller.AccountController;
import com.bank.model.Account;
import com.bank.model.Customer;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.HBox;

public class DashboardView {

    private AccountController controller = new AccountController();

    // Opens the dashboard for a logged-in customer
    public void show(Customer customer) {
        Stage stage = new Stage();

        Label title = new Label("Welcome, " + customer.getName());

        // A table with three columns
        TableView<Account> table = new TableView<>();

        TableColumn<Account, String> numberColumn = new TableColumn<>("Account number");
        numberColumn.setCellValueFactory(row ->
                new SimpleStringProperty(row.getValue().getAccountNumber()));

        TableColumn<Account, String> typeColumn = new TableColumn<>("Type");
        typeColumn.setCellValueFactory(row ->
                new SimpleStringProperty(
                        row.getValue().getClass().getSimpleName().replace("Account", "")));

        TableColumn<Account, String> balanceColumn = new TableColumn<>("Balance");
        balanceColumn.setCellValueFactory(row ->
                new SimpleStringProperty(String.format("P%.2f", row.getValue().getBalance())));

        table.getColumns().add(numberColumn);
        table.getColumns().add(typeColumn);
        table.getColumns().add(balanceColumn);

        // the controller will supply the data, the view only shows it
        table.setItems(FXCollections.observableArrayList(controller.getAccounts(customer)));
        Runnable refresh = () -> table.setItems(FXCollections.observableArrayList(
                controller.getAccounts(customer)));

        Button openButton = new Button("Open account");
        openButton.setOnAction(e -> new OpenAccountView().show(customer, refresh));

        Button depositButton = new Button("Deposit");
        depositButton.setOnAction(e -> {
            Account selected = table.getSelectionModel().getSelectedItem();
            if (selected == null) {
                new Alert(Alert.AlertType.ERROR, "Select an account first").showAndWait();
                return;
            }
            TextInputDialog dialog = new TextInputDialog();
            dialog.setHeaderText("Deposit into " + selected.getAccountNumber());
            dialog.setContentText("Amount:");
            dialog.showAndWait().ifPresent(text -> {
                try {
                    controller.deposit(customer, selected.getAccountNumber(),
                                       Double.parseDouble(text));
                    refresh.run();
                } catch (NumberFormatException ex) {
                    new Alert(Alert.AlertType.ERROR, "Amount must be a number").showAndWait();
                } catch (IllegalArgumentException ex) {
                    new Alert(Alert.AlertType.ERROR, ex.getMessage()).showAndWait();
                }
            });
        });

        Button interestButton = new Button("Pay interest");
        interestButton.setOnAction(e -> {
            controller.payInterest(customer);
            refresh.run();
        });

        HBox buttons = new HBox(10, openButton, depositButton, interestButton);
        VBox layout = new VBox(10, title, table, buttons);

        stage.setScene(new Scene(layout, 480, 350));
        stage.setTitle("Dashboard");
        stage.show();
    }
}
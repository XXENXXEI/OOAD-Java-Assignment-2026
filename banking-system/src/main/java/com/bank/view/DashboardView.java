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
        Button openButton = new Button("Open account");
        openButton.setOnAction(e -> new OpenAccountView().show(customer, () ->
        table.setItems(FXCollections.observableArrayList(
            controller.getAccounts(customer)))));

        VBox layout = new VBox(10, title, table, openButton);
        layout.setPadding(new Insets(20));

        stage.setScene(new Scene(layout, 480, 350));
        stage.setTitle("Dashboard");
        stage.show();
    }
}
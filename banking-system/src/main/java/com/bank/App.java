package com.bank;

import com.bank.controller.CustomerController;
import com.bank.util.DatabaseSetup;

public class App {
    public static void main(String[] args) {
        DatabaseSetup.createTables();

        CustomerController controller = new CustomerController();
        try {
            controller.register("Thato", "2005-03-14", "thato@mail.com",
                                "71234567", "Gaborone", "pass123");
            System.out.println("Registered!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
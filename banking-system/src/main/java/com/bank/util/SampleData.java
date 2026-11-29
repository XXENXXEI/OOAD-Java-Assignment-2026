package com.bank.util;

import com.bank.controller.CustomerController;

public class SampleData {

    // name, email
    private static final String[][] PEOPLE = {
        {"Peo Pilchards",     "Peomayo@gmail.com"},
        {"Ragadi Robala",     "Ragsriches@gmail.com"},
        {"Wagago Wort",       "Wortswern@gmail.com"},
        {"Johnny Silverhand", "Silverhand@gmail.com"},
        {"Ehgg Carrier",      "BlightTwn@gmail.com"},
        {"Quee Lahg",         "Flmspider@gmail.com"},
        {"Neo Nnele",         "Nnelenow@gmail.com"},
        {"Lepe Lerrre",       "Lepzola@gmail.com"},
        {"Pula Madi",         "Pulafalling@gmail.com"},
        {"Anele Aimer",       "AimerJP@gmail.com"}
    };

    // will register all 10 customers and Skips anyone already in the database
    public static void load() {
        DatabaseSetup.createTables();
        CustomerController controller = new CustomerController();

        for (String[] p : PEOPLE) {
            try {
                controller.register(p[0], "2000-01-01", p[1],
                                    "71000000", "Gaborone", "password123");
            } catch (IllegalArgumentException e) {
                System.out.println("Skipped " + p[1] + ": " + e.getMessage());
            }
        }
        System.out.println("Sample data loaded.");
    }
}
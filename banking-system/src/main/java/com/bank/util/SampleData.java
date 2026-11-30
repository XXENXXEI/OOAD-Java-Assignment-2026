package com.bank.util;

import com.bank.controller.CustomerController;
import com.bank.controller.AccountController;
import com.bank.dao.CustomerDAO;
import com.bank.model.Customer;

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
                controller.register(p[0], "2000-01-01", p[1], "71000000", "Gaborone", "password123");
            } 
            
            catch (IllegalArgumentException e) {
                System.out.println("Skipped " + p[1] + ": " + e.getMessage());
            }
        }
        loadAccounts();
        System.out.println("Sample data loaded.");
    }

        // will give some of the sampl customers accounts
    private static void loadAccounts() {
        AccountController ac = new AccountController();
        CustomerDAO dao = new CustomerDAO();

        open(ac, dao, "Peomayo@gmail.com",    "SAVINGS",    "S001", 1000);
        open(ac, dao, "Peomayo@gmail.com",    "INVESTMENT", "I001", 1000);
        open(ac, dao, "Ragsriches@gmail.com", "CHEQUE",     "C001", 500);
        open(ac, dao, "Wortswern@gmail.com",  "SAVINGS",    "S002", 2500);
        open(ac, dao, "Silverhand@gmail.com", "INVESTMENT", "I002", 5000);
        open(ac, dao, "Silverhand@gmail.com", "CHEQUE",     "C002", 1500);
        open(ac, dao, "BlightTwn@gmail.com",  "SAVINGS",    "S003", 800);
        open(ac, dao, "Flmspider@gmail.com",  "INVESTMENT", "I003", 750);
        open(ac, dao, "Nnelenow@gmail.com",   "CHEQUE",     "C003", 1200);
        open(ac, dao, "Lepzola@gmail.com",    "SAVINGS",    "S004", 300);
        open(ac, dao, "Pulafalling@gmail.com","INVESTMENT", "I004", 2000);
        open(ac, dao, "AimerJP@gmail.com",    "CHEQUE",     "C004", 900);
    }

    
    private static void open(AccountController ac, CustomerDAO dao, String email, String type, String number, double deposit) {
        Customer c = dao.findByEmail(email);
        try {
            ac.openAccount(c, type, number, "Main", deposit,"BAC", "E-" + number, "Gaborone");
        } 
        catch (IllegalArgumentException e) {
            System.out.println("Skipped " + number + ": " + e.getMessage());
        }
    }
}
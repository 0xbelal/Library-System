package org.example;
import repository.DatabaseConfig;
import presentation.ConsoleMenu;

public class Main {
    public static void main(String[] args) {
        DatabaseConfig.initializeDatabase();
        ConsoleMenu app = new ConsoleMenu();

        app.start();
    }
}
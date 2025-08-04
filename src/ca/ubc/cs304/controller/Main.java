package ca.ubc.cs304.controller;

import ca.ubc.cs304.database.DatabaseConnectionHandler;
import ca.ubc.cs304.ui.LoginWindow;


public class Main {

    private static DatabaseConnectionHandler dbHandler;

    public static void main(String[] args) {
        System.out.println("Launching OAMS...");

        dbHandler = new DatabaseConnectionHandler();

        LoginWindow loginWindow = new LoginWindow(dbHandler);
            loginWindow.showFrame(); // Show login window
    }
}

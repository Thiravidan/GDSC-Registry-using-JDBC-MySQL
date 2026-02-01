package com.gdsc.ui;

import com.gdsc.dao.UserDAO;
import com.gdsc.model.User;
import java.util.Scanner;

public class AuthMenu {
    private final UserDAO userDAO = new UserDAO();
    private final Scanner scanner;

    public AuthMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public User show() {
        System.out.println("\n--- Welcome ---");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.print("Enter choice: ");

        String choice = scanner.nextLine();
        switch (choice) {
            case "1": return login();
            case "2": register(); break;
            case "3": System.exit(0);
            default: System.out.println("Invalid choice.");
        }
        return null;
    }

    private User login() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        try {
            User user = userDAO.login(username, password);
            if (user != null) {
                System.out.println("\n[+] Login successful! Welcome " + user.getUsername());
                return user;
            } else {
                System.out.println("\n[!] Invalid credentials.");
            }
        } catch (IllegalStateException e) {
            System.out.println("\n[!] " + e.getMessage());
        }
        return null;
    }

    private void register() {
        System.out.print("Choose Username: ");
        String username = scanner.nextLine();
        System.out.print("Choose Password: ");
        String password = scanner.nextLine();

        if (userDAO.register(username, password)) {
            System.out.println("\n[+] Registration successful! Your account is PENDING approval.");
        } else {
            System.out.println("\n[!] Username already exists.");
        }
    }
}

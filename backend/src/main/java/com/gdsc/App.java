package com.gdsc;

import com.gdsc.model.User;
import com.gdsc.ui.AdminMenu;
import com.gdsc.ui.AuthMenu;
import com.gdsc.ui.MemberMenu;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        System.out.println("Welcome to GDSC Workshop Registry (Console Edition)");

        try (Scanner scanner = new Scanner(System.in)) {
            User currentUser = null;

            // Auth Loop
            while (true) {
                // 1. Authenticate
                AuthMenu authMenu = new AuthMenu(scanner);
                while (currentUser == null) {
                    currentUser = authMenu.show();
                }

                // 2. Main Logic based on Role
                boolean loggedIn = true;
                while (loggedIn) {
                    if (currentUser.isAdmin()) {
                        loggedIn = new AdminMenu(scanner).show();
                    } else {
                        loggedIn = new MemberMenu(scanner).show();
                    }
                }
                
                // If loop breaks, user logged out -> currentUser null -> verify loop continues
                currentUser = null;
            }
        }
    }
}

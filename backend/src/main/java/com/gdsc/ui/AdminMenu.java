package com.gdsc.ui;

import com.gdsc.dao.UserDAO;
import com.gdsc.dao.WorkshopDAO;
import com.gdsc.model.User;
import com.gdsc.model.Workshop;
import java.util.List;
import java.util.Scanner;

public class AdminMenu {
    private final WorkshopDAO workshopDAO = new WorkshopDAO();
    private final UserDAO userDAO = new UserDAO();
    private final Scanner scanner;

    public AdminMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public boolean show() {
        System.out.println("\n--- Admin Menu ---");
        System.out.println("1. List Workshops");
        System.out.println("2. Add Workshop");
        System.out.println("3. Update Workshop");
        System.out.println("4. Delete Workshop");
        System.out.println("5. Search Workshops");
        System.out.println("6. ----------------");
        System.out.println("7. Approvals (Member Request)");
        System.out.println("8. Logout");
        System.out.print("Enter choice: ");

        String choice = scanner.nextLine();
        switch (choice) {
            case "1": listWorkshops(); break;
            case "2": addWorkshop(); break;
            case "3": updateWorkshop(); break;
            case "4": deleteWorkshop(); break;
            case "5": searchWorkshops(); break;
            case "7": showApprovals(); break;
            case "8": return false; // Logout
            default: System.out.println("Invalid choice.");
        }
        return true;
    }

    private void listWorkshops() {
        printWorkshops(workshopDAO.getAllWorkshops());
    }

    private void addWorkshop() {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Speaker: ");
        String speaker = scanner.nextLine();
        System.out.print("Date (YYYY-MM-DD HH:MM:SS): ");
        String date = scanner.nextLine();

        workshopDAO.addWorkshop(new Workshop(0, title, speaker, date));
        System.out.println("[+] Workshop added.");
    }

    private void updateWorkshop() {
        System.out.print("ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("New Title (Enter to skip): ");
        String title = scanner.nextLine();
        System.out.print("New Speaker (Enter to skip): ");
        String speaker = scanner.nextLine();
        System.out.print("New Date (Enter to skip): ");
        String date = scanner.nextLine();

        if (workshopDAO.updateWorkshop(new Workshop(id, title, speaker, date))) {
            System.out.println("[+] Workshop updated.");
        } else {
            System.out.println("[!] ID not found.");
        }
    }

    private void deleteWorkshop() {
        System.out.print("ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        if (workshopDAO.deleteWorkshop(id)) {
            System.out.println("[+] Workshop deleted.");
        } else {
            System.out.println("[!] ID not found.");
        }
    }

    private void searchWorkshops() {
        System.out.print("Search query: ");
        String q = scanner.nextLine();
        printWorkshops(workshopDAO.searchWorkshops(q));
    }

    private void showApprovals() {
        System.out.println("\n--- Pending Approvals ---");
        List<User> pending = userDAO.getPendingUsers();

        if (pending.isEmpty()) {
            System.out.println("No pending approvals.");
            return;
        }

        for (User u : pending) {
            System.out.printf("ID: %d | Username: %s%n", u.getId(), u.getUsername());
        }

        System.out.print("\nEnter User ID to approve (or 0 to cancel): ");
        int id = Integer.parseInt(scanner.nextLine());
        
        if (id != 0) {
            if (userDAO.approveUser(id)) System.out.println("[+] User approved.");
            else System.out.println("[!] User ID not found.");
        }
    }

    private void printWorkshops(List<Workshop> list) {
        System.out.printf("%-5s %-30s %-20s %-20s%n", "ID", "Title", "Speaker", "Date");
        System.out.println("-----------------------------------------------------------------------------");
        for (Workshop w : list) {
            System.out.printf("%-5d %-30s %-20s %-20s%n", w.getId(), w.getTitle(), w.getSpeaker(), w.getDate());
        }
    }
}

package com.gdsc.ui;

import com.gdsc.dao.WorkshopDAO;
import com.gdsc.model.Workshop;
import java.util.List;
import java.util.Scanner;

public class MemberMenu {
    private final WorkshopDAO workshopDAO = new WorkshopDAO();
    private final Scanner scanner;

    public MemberMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public boolean show() {
        System.out.println("\n--- Member Menu ---");
        System.out.println("1. List Workshops");
        System.out.println("2. Search Workshops");
        System.out.println("3. Logout");
        System.out.print("Enter choice: ");

        String choice = scanner.nextLine();
        switch (choice) {
            case "1": listWorkshops(); break;
            case "2": searchWorkshops(); break;
            case "3": return false; // Logout
            default: System.out.println("Invalid choice.");
        }
        return true; // Continue loop
    }

    private void listWorkshops() {
        printWorkshops(workshopDAO.getAllWorkshops());
    }

    private void searchWorkshops() {
        System.out.print("Search query: ");
        String q = scanner.nextLine();
        printWorkshops(workshopDAO.searchWorkshops(q));
    }

    private void printWorkshops(List<Workshop> list) {
        System.out.printf("%-5s %-30s %-20s %-20s%n", "ID", "Title", "Speaker", "Date");
        System.out.println("-----------------------------------------------------------------------------");
        for (Workshop w : list) {
            System.out.printf("%-5d %-30s %-20s %-20s%n", w.getId(), w.getTitle(), w.getSpeaker(), w.getDate());
        }
    }
}

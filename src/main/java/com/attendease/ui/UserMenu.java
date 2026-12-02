package com.attendease.ui;

import com.attendease.model.User;

import java.util.Scanner;

/**
 * Menu shown after a successful login. Logout returns to the main menu.
 */
public class UserMenu {

    private final Scanner sc;

    public UserMenu(Scanner sc) {
        this.sc = sc;
    }

    public void show(User user) {
        System.out.println("\nWelcome, " + user.username() + "! (Role: " + user.roles()
                + ", Status: " + user.status() + ")");
        if ("PENDING".equals(user.status())) {
            System.out.println("Note: your account is still pending approval.");
        }

        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n--- " + user.roles() + " Menu ---");
            System.out.println("1. View my profile");
            System.out.println("2. Logout");
            System.out.print("Choose: ");

            switch (sc.nextLine().trim()) {
                case "1" -> {
                    System.out.println("ID: " + user.id());
                    System.out.println("Username: " + user.username());
                    System.out.println("Role: " + user.roles());
                    System.out.println("Status: " + user.status());
                }
                case "2" -> {
                    System.out.println("Logged out. Returning to main menu...");
                    loggedIn = false;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}

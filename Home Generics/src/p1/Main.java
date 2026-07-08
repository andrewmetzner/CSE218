package p1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        UserDatabase<Login<String, ?>> database = new UserDatabase<>();

        System.out.println("=== Create Account ===");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.println("Choose login type:");
        System.out.println("1 - PIN (number)");
        System.out.println("2 - Password (text)");
        System.out.print("Choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            System.out.print("Enter PIN: ");
            int pin = scanner.nextInt();
            database.addUser(new Login<>(username, pin));
        } else {
            System.out.print("Enter password: ");
            String password = scanner.nextLine();
            database.addUser(new Login<>(username, password));
        }

        System.out.println("\n=== Login ===");
        System.out.print("Enter username: ");
        String loginUser = scanner.nextLine();

        System.out.print("Enter credential: ");
        String credentialInput = scanner.nextLine();

        boolean success;

        try {
            int pinAttempt = Integer.parseInt(credentialInput);
            success = database.authenticate(loginUser, pinAttempt);
        } catch (NumberFormatException e) {
            success = database.authenticate(loginUser, credentialInput);
        }

        if (success) {
            System.out.println("Login successful~~!");
        } else {
            System.out.println("Login failed!!!");
        }

        scanner.close();
    }
}
package com.example.Currency_Converter_DevOps;

import java.util.Scanner;
import java.util.Locale;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        int choice;
        double amount;
        double result;

        // Fixed sample exchange rates
        final double USD = 85.00;
        final double EUR = 95.00;
        final double GBP = 110.00;

        System.out.println("================================");
        System.out.println("       CURRENCY CONVERTER");
        System.out.println("================================");

        while (true) {

            System.out.println("\n1. INR to USD");
            System.out.println("2. USD to INR");
            System.out.println("3. INR to EUR");
            System.out.println("4. EUR to INR");
            System.out.println("5. INR to GBP");
            System.out.println("6. GBP to INR");
            System.out.println("7. Exit");

            System.out.print("\nEnter choice: ");

            if (!scanner.hasNext()) {
                break;
            }

            if (!scanner.hasNextInt()) {
                System.out.println("Enter a valid choice!");
                scanner.next();
                continue;
            }

            choice = scanner.nextInt();

            if (choice == 7) {
                System.out.println("Thank you for using Currency Converter!");
                break;
            }

            if (choice < 1 || choice > 6) {
                System.out.println("Invalid choice!");
                continue;
            }

            System.out.print("Enter amount: ");

            if (!scanner.hasNext()) {
                break;
            }

            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid amount!");
                scanner.next();
                continue;
            }

            amount = scanner.nextDouble();

            if (amount < 0 || !Double.isFinite(amount)) {
                System.out.println("Enter a valid non-negative amount!");
                continue;
            }

            switch (choice) {

                case 1:
                    result = amount / USD;
                    System.out.printf(Locale.US,
                            "Result: %.2f USD%n", result);
                    break;

                case 2:
                    result = amount * USD;
                    System.out.printf(Locale.US,
                            "Result: %.2f INR%n", result);
                    break;

                case 3:
                    result = amount / EUR;
                    System.out.printf(Locale.US,
                            "Result: %.2f EUR%n", result);
                    break;

                case 4:
                    result = amount * EUR;
                    System.out.printf(Locale.US,
                            "Result: %.2f INR%n", result);
                    break;

                case 5:
                    result = amount / GBP;
                    System.out.printf(Locale.US,
                            "Result: %.2f GBP%n", result);
                    break;

                case 6:
                    result = amount * GBP;
                    System.out.printf(Locale.US,
                            "Result: %.2f INR%n", result);
                    break;
            }
        }

        scanner.close();
    }
}
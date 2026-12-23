package com.example.Currency_Converter_DevOps;

import java.util.Scanner;
import java.util.Locale;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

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
            System.out.println("7. INR to JPY");
            System.out.println("8. JPY to INR");
            System.out.println("9. Exit");

            System.out.print("Enter choice: ");

            if (!scanner.hasNext()) {
                break;
            }

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input!");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            if (choice == 9) {
                System.out.println("Thank you!");
                break;
            }

            if (choice < 1 || choice > 8) {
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

            double amount = scanner.nextDouble();

            try {

                double result =
                    CurrencyConverter.convert(choice, amount);

                String currency =
                    CurrencyConverter.getCurrency(choice);

                System.out.printf(Locale.US,
                    "Result: %.2f %s%n", result, currency);

            } catch (IllegalArgumentException e) {

                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }
}
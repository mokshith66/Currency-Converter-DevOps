
package com.example.Currency_Converter_DevOps;

public class CurrencyConverter {

    // Fixed sample exchange rates
    private static final double USD = 85.00;
    private static final double EUR = 95.00;
    private static final double GBP = 110.00;
    private static final double JPY = 1.80;

    public static double convert(int choice, double amount) {

        if (amount < 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("Invalid amount");
        }

        return switch (choice) {
            case 1 -> amount / USD;
            case 2 -> amount * USD;
            case 3 -> amount / EUR;
            case 4 -> amount * EUR;
            case 5 -> amount / GBP;
            case 6 -> amount * GBP;
            case 7 -> amount * JPY;
            case 8 -> amount / JPY;

            default -> throw new IllegalArgumentException(
                    "Invalid conversion choice");
        };
    }

    public static String getCurrency(int choice) {

        return switch (choice) {
            case 1 -> "USD";
            case 2, 4, 6, 8 -> "INR";
            case 3 -> "EUR";
            case 5 -> "GBP";
            case 7 -> "JPY";

            default -> throw new IllegalArgumentException(
                    "Invalid conversion choice");
        };
    }
}

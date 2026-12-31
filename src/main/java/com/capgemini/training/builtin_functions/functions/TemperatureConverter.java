package com.capgemini.training.builtin_functions.functions;

import java.util.Scanner;

/**
 * Converts temperatures between Fahrenheit and Celsius using separate functions.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class TemperatureConverter {
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("1. Fahrenheit to Celsius");
        System.out.println("2. Celsius to Fahrenheit");
        System.out.print("Choose option (1 or 2): ");
        int choice = input.nextInt();

        if (choice == 1) {
            System.out.print("Enter temperature in Fahrenheit: ");
            double f = input.nextDouble();
            System.out.printf("Celsius: %.2f%n", fahrenheitToCelsius(f));
        } else if (choice == 2) {
            System.out.print("Enter temperature in Celsius: ");
            double c = input.nextDouble();
            System.out.printf("Fahrenheit: %.2f%n", celsiusToFahrenheit(c));
        } else {
            System.out.println("Invalid option.");
        }

        input.close();
    }
}

package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Converts a temperature from Celsius to Fahrenheit.
 *
 * @author Anand
 * @since 28-12-2026
 */
public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = scanner.nextDouble();

        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
        System.out.println("Temperature in Fahrenheit = " + fahrenheit);

        scanner.close();
    }
}

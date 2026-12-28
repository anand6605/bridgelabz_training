package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Finds the sum of numbers entered by the user until 0 is entered.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class SumUntilZero {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Initialize total and read first number
        double total = 0.0;
        System.out.print("Enter a number (0 to stop): ");
        double value = input.nextDouble();

        // Keep adding until user enters 0
        while (value != 0.0) {
            total += value;
            System.out.print("Enter a number (0 to stop): ");
            value = input.nextDouble();
        }

        // Display total sum
        System.out.println("The total sum is " + total);

        input.close();
    }
}

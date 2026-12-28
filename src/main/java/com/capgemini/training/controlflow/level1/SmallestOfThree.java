package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks if the first number is the smallest of three numbers.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class SmallestOfThree {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read three numbers
        System.out.print("Enter first number: ");
        double number1 = input.nextDouble();
        System.out.print("Enter second number: ");
        double number2 = input.nextDouble();
        System.out.print("Enter third number: ");
        double number3 = input.nextDouble();

        // Check if the first number is the smallest
        boolean isFirstSmallest = (number1 <= number2 && number1 <= number3);

        // Display result
        System.out.println("Is the first number the smallest? " + isFirstSmallest);

        input.close();
    }
}

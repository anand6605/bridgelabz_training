package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks if a number entered by the user is divisible by 5.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class DivisibleByFive {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Prompt and read the number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check divisibility by 5
        boolean isDivisible = (number % 5 == 0);

        // Display the result
        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);

        input.close();
    }
}

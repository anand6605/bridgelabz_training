package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Counts down from a user-input value to 1 using a while loop for a rocket launch.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class RocketCountdownWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read countdown start value
        System.out.print("Enter countdown starting number: ");
        int counter = input.nextInt();

        // Count down using while loop
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        input.close();
    }
}

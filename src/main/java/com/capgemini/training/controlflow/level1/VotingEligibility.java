package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Checks whether a person can vote based on age (>= 18).
 *
 * @author Anand
 * @since 29-12-2026
 */
public class VotingEligibility {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read person's age
        System.out.print("Enter age: ");
        int age = input.nextInt();

        // Check voting eligibility
        if (age >= 18) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }

        input.close();
    }
}

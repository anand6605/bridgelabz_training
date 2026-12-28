package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Calculates a 5% bonus for employees with more than 5 years of service.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class EmployeeBonus {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read salary and years of service
        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Calculate bonus if years of service > 5
        double bonus = 0.0;
        if (yearsOfService > 5) {
            bonus = salary * 0.05;
        }

        // Display bonus amount
        System.out.println("The bonus amount is INR " + bonus);

        input.close();
    }
}

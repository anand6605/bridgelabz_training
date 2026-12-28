package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Calculates a 5% bonus for employees with more than 5 years of service.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        double bonus = (yearsOfService > 5) ? salary * 0.05 : 0.0;
        System.out.println("The bonus amount is INR " + bonus);

        input.close();
    }
}

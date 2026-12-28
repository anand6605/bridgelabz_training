package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates base raised to an exponent without using loops or conditionals.
 *
 * @author Anand
 * @since 28-12-2026
 */
public class PowerCalculation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the base: ");
        double base = scanner.nextDouble();

        System.out.print("Enter the exponent: ");
        double exponent = scanner.nextDouble();

        double result = Math.pow(base, exponent);
        System.out.println(base + " raised to the power " + exponent + " = " + result);

        scanner.close();
    }
}

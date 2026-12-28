package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Calculates simple interest from principal, rate, and time.
 *
 * @author Anand
 * @since 28-12-2026
 */
public class SimpleInterest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double principal = scanner.nextDouble();

        System.out.print("Enter rate of interest: ");
        double rate = scanner.nextDouble();

        System.out.print("Enter time period (in years): ");
        double time = scanner.nextDouble();

        double simpleInterest = (principal * rate * time) / 100.0;
        System.out.println("Simple Interest = " + simpleInterest);

        scanner.close();
    }
}

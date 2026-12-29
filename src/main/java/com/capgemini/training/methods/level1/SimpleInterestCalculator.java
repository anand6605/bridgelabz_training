package com.capgemini.training.methods.level1;

import java.util.Scanner;

/**
 * Calculates Simple Interest using a method given principal, rate, and time.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class SimpleInterestCalculator {
    public static double calculateSimpleInterest(double principal, double rate, double time) {
        return (principal * rate * time) / 100.0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double principal = input.nextDouble();
        System.out.print("Enter rate of interest: ");
        double rate = input.nextDouble();
        System.out.print("Enter time (in years): ");
        double time = input.nextDouble();

        double simpleInterest = calculateSimpleInterest(principal, rate, time);
        System.out.println(
            "The Simple Interest is " + simpleInterest
            + " for Principal " + principal
            + ", Rate of Interest " + rate
            + " and Time " + time
        );

        input.close();
    }
}

package com.capgemini.training.programmingelement;

import java.util.Scanner;

/**
 * Takes two numbers as input from the user and prints their sum.
 *
 * @author Anand
 * @since 28-12-2026
 */
public class AddTwoNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double firstNumber = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double secondNumber = scanner.nextDouble();

        double sum = firstNumber + secondNumber;
        System.out.println("Sum = " + sum);

        scanner.close();
    }
}

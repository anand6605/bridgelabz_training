package com.capgemini.training.builtin_functions.functions;

import java.util.Scanner;

/**
 * Performs basic arithmetic operations using a separate function for each operation.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class BasicCalculator {
    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double a = input.nextDouble();
        System.out.print("Enter second number: ");
        double b = input.nextDouble();

        System.out.print("Choose operation (+, -, *, /): ");
        char op = input.next().charAt(0);

        switch (op) {
            case '+':
                System.out.println("Result: " + add(a, b));
                break;
            case '-':
                System.out.println("Result: " + subtract(a, b));
                break;
            case '*':
                System.out.println("Result: " + multiply(a, b));
                break;
            case '/':
                try {
                    System.out.println("Result: " + divide(a, b));
                } catch (ArithmeticException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;
            default:
                System.out.println("Invalid operation.");
        }

        input.close();
    }
}

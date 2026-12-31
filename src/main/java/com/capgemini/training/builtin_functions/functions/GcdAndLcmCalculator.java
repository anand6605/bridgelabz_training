package com.capgemini.training.builtin_functions.functions;

import java.util.Scanner;

/**
 * Calculates the Greatest Common Divisor (GCD) and Least Common Multiple (LCM) of two numbers.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class GcdAndLcmCalculator {
    public static int calculateGCD(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static int calculateLCM(int a, int b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        return Math.abs(a * b) / calculateGCD(a, b);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int first = input.nextInt();
        System.out.print("Enter second number: ");
        int second = input.nextInt();

        System.out.println("GCD: " + calculateGCD(first, second));
        System.out.println("LCM: " + calculateLCM(first, second));

        input.close();
    }
}

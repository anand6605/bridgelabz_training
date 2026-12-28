package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Checks if a number is an Abundant Number (sum of proper divisors > number).
 *
 * @author Anand
 * @since 29-12-2026
 */
public class AbundantNumberChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        int sum = 0;
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }

        if (sum > number) {
            System.out.println(number + " is an Abundant Number");
        } else {
            System.out.println(number + " is not an Abundant Number");
        }

        input.close();
    }
}

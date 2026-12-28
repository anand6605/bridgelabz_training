package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Checks if a number is a Harshad Number (divisible by the sum of its digits).
 *
 * @author Anand
 * @since 29-12-2026
 */
public class HarshadNumberChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        int temp = number;
        int sum = 0;

        while (temp != 0) {
            sum += temp % 10;
            temp = temp / 10;
        }

        if (sum != 0 && number % sum == 0) {
            System.out.println(number + " is a Harshad Number");
        } else {
            System.out.println(number + " is not a Harshad Number");
        }

        input.close();
    }
}

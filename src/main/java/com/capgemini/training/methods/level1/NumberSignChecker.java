package com.capgemini.training.methods.level1;

import java.util.Scanner;

/**
 * Returns -1 for negative, 1 for positive, and 0 for zero using a method.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class NumberSignChecker {
    public static int checkNumberSign(int number) {
        if (number > 0) {
            return 1;
        } else if (number < 0) {
            return -1;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        int sign = checkNumberSign(number);
        System.out.println("Result: " + sign);

        input.close();
    }
}

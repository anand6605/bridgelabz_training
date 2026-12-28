package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Prints odd and even numbers between 1 and the number entered by the user.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class OddAndEvenNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number >= 1) {
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " is an even number");
                } else {
                    System.out.println(i + " is an odd number");
                }
            }
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        input.close();
    }
}

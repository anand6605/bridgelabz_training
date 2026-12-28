package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Calculates number raised to power using a for loop.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class PowerFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base number (positive integer): ");
        int number = input.nextInt();
        System.out.print("Enter power (non-negative integer): ");
        int power = input.nextInt();

        long result = 1;
        for (int i = 1; i <= power; i++) {
            result *= number;
        }

        System.out.println(number + " raised to the power " + power + " is " + result);
        input.close();
    }
}

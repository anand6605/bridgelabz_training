package com.capgemini.training.methods.level1;

import java.util.Scanner;

/**
 * Divides N chocolates among M children using findRemainderAndQuotient().
 *
 * @author Anand
 * @since 29-12-2026
 */
public class ChocolateDistribution {
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int quotient = number / divisor;
        int remainder = number % divisor;
        return new int[]{quotient, remainder};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = input.nextInt();
        System.out.print("Enter number of children: ");
        int numberOfChildren = input.nextInt();

        int[] result = findRemainderAndQuotient(numberOfChocolates, numberOfChildren);
        System.out.println(
            "Each child gets " + result[0] + " chocolates, remaining chocolates: " + result[1]
        );

        input.close();
    }
}

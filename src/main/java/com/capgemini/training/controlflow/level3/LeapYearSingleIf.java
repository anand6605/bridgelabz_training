package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Checks whether a year (>= 1582) is a Leap Year using a single if condition with logical operators.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class LeapYearSingleIf {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a year (>= 1582): ");
        int year = input.nextInt();

        if (year >= 1582 && ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }

        input.close();
    }
}

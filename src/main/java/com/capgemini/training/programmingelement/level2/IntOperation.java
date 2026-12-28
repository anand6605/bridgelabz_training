package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Demonstrates operator precedence using integer operations.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class IntOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter integer a: ");
        int a = input.nextInt();

        System.out.print("Enter integer b: ");
        int b = input.nextInt();

        System.out.print("Enter integer c: ");
        int c = input.nextInt();

        int op1 = a + b * c;
        int op2 = a * b + c;
        int op3 = c + a / b;
        int op4 = a % b + c;

        System.out.println(
            "The results of Int Operations are " + op1 + ", " + op2 + ", " + op3 + ", and " + op4
        );
        input.close();
    }
}

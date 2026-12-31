package com.capgemini.training.strings.level1;

import java.util.Scanner;

/**
 * Demonstrates generating and handling IllegalArgumentException (via substring with start > end).
 *
 * @author Anand
 * @since 31-12-2026
 */
public class IllegalArgumentDemo {
    public static void generateException(String text) {
        if (text.length() < 2) {
            throw new IllegalArgumentException("Start index is greater than end index.");
        }
        System.out.println(text.substring(2, 1));
    }

    public static void handleException(String text) {
        try {
            if (text.length() < 2) {
                throw new IllegalArgumentException("Start index is greater than end index.");
            }
            System.out.println(text.substring(2, 1));
        } catch (IllegalArgumentException e) {
            System.out.println("Caught IllegalArgumentException: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = input.next();

        try {
            generateException(text);
        } catch (RuntimeException e) {
            System.out.println("generateException() threw: " + e);
        }
        handleException(text);

        input.close();
    }
}

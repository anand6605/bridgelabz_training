package com.capgemini.training.strings.level1;

import java.util.Scanner;

/**
 * Demonstrates generating and handling NumberFormatException using Integer.parseInt().
 *
 * @author Anand
 * @since 31-12-2026
 */
public class NumberFormatDemo {
    public static void generateException(String text) {
        int value = Integer.parseInt(text);
        System.out.println("Parsed value: " + value);
    }

    public static void handleException(String text) {
        try {
            int value = Integer.parseInt(text);
            System.out.println("Parsed value: " + value);
        } catch (NumberFormatException e) {
            System.out.println("Caught NumberFormatException: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter text to parse as integer: ");
        String text = input.next();

        try {
            generateException(text);
        } catch (NumberFormatException e) {
            System.out.println("generateException() threw: " + e);
        }
        handleException(text);

        input.close();
    }
}

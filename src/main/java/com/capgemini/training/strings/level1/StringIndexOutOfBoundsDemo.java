package com.capgemini.training.strings.level1;

import java.util.Scanner;

/**
 * Demonstrates generating and handling StringIndexOutOfBoundsException.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class StringIndexOutOfBoundsDemo {
    public static void generateException(String text) {
        System.out.println(text.charAt(text.length()));
    }

    public static void handleException(String text) {
        try {
            System.out.println(text.charAt(text.length()));
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Caught StringIndexOutOfBoundsException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = input.next();

        try {
            generateException(text);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("generateException() threw: " + e);
        }
        handleException(text);

        input.close();
    }
}

package com.capgemini.training.builtin_functions.strings;

import java.util.Scanner;

/**
 * Reverses a given string without using any built-in reverse functions.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class ReverseString {
    public static String reverse(String text) {
        StringBuilder reversed = new StringBuilder();
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed.append(text.charAt(i));
        }
        return reversed.toString();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = input.nextLine();

        System.out.println("Reversed string: " + reverse(text));

        input.close();
    }
}

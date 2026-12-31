package com.capgemini.training.builtin_functions.strings;

import java.util.Scanner;

/**
 * Removes all duplicate characters from a given string and returns the modified string.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class RemoveDuplicateCharacters {
    public static String removeDuplicates(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (result.indexOf(String.valueOf(ch)) == -1) {
                result.append(ch);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = input.nextLine();

        System.out.println("Modified string: " + removeDuplicates(text));

        input.close();
    }
}

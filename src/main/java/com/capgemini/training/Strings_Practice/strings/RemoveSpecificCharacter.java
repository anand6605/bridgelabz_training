package com.capgemini.training.builtin_functions.strings;

import java.util.Scanner;

/**
 * Removes all occurrences of a specific character from a given string.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class RemoveSpecificCharacter {
    public static String removeCharacter(String text, char target) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch != target) {
                result.append(ch);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = input.nextLine();
        System.out.print("Enter character to remove: ");
        char target = input.next().charAt(0);

        System.out.println("Modified String: \"" + removeCharacter(text, target) + "\"");

        input.close();
    }
}

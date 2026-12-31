package com.capgemini.training.builtin_functions.strings;

import java.util.Scanner;

/**
 * Toggles the case of each character in a given string (upper to lower and vice versa).
 *
 * @author Anand
 * @since 31-12-2026
 */
public class ToggleCase {
    public static String toggleCase(String text) {
        StringBuilder toggled = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isUpperCase(ch)) {
                toggled.append(Character.toLowerCase(ch));
            } else if (Character.isLowerCase(ch)) {
                toggled.append(Character.toUpperCase(ch));
            } else {
                toggled.append(ch);
            }
        }
        return toggled.toString();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = input.nextLine();

        System.out.println("Toggled string: " + toggleCase(text));

        input.close();
    }
}

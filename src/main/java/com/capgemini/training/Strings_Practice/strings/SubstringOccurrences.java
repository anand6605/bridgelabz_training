package com.capgemini.training.builtin_functions.strings;

import java.util.Scanner;

/**
 * Counts how many times a given substring occurs in a string.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class SubstringOccurrences {
    public static int countOccurrences(String text, String sub) {
        if (sub.isEmpty()) {
            return 0;
        }
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(sub, index)) != -1) {
            count++;
            index += sub.length();
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the main string: ");
        String text = input.nextLine();
        System.out.print("Enter the substring to count: ");
        String sub = input.nextLine();

        System.out.println("Occurrences: " + countOccurrences(text, sub));

        input.close();
    }
}

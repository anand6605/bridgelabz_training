package com.capgemini.training.builtin_functions.strings;

import java.util.Scanner;

/**
 * Compares two strings lexicographically without using built-in compareTo().
 *
 * @author Anand
 * @since 31-12-2026
 */
public class CompareStringsLexicographically {
    public static int compareStrings(String first, String second) {
        int minLength = Math.min(first.length(), second.length());
        for (int i = 0; i < minLength; i++) {
            if (first.charAt(i) != second.charAt(i)) {
                return first.charAt(i) - second.charAt(i);
            }
        }
        return first.length() - second.length();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter String 1: ");
        String first = input.nextLine();
        System.out.print("Enter String 2: ");
        String second = input.nextLine();

        int result = compareStrings(first, second);
        if (result < 0) {
            System.out.println("\"" + first + "\" comes before \"" + second + "\" in lexicographical order");
        } else if (result > 0) {
            System.out.println("\"" + first + "\" comes after \"" + second + "\" in lexicographical order");
        } else {
            System.out.println("Both strings are equal");
        }

        input.close();
    }
}

package com.capgemini.training.strings.level1;

import java.util.Scanner;

/**
 * Compares two strings using charAt() and verifies the result with equals().
 *
 * @author Anand
 * @since 31-12-2026
 */
public class CompareStrings {
    public static boolean compareUsingCharAt(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }
        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String first = input.next();
        System.out.print("Enter second string: ");
        String second = input.next();

        boolean charAtResult = compareUsingCharAt(first, second);
        boolean equalsResult = first.equals(second);

        System.out.println("Comparison using charAt(): " + charAtResult);
        System.out.println("Comparison using equals(): " + equalsResult);
        System.out.println("Results match: " + (charAtResult == equalsResult));

        input.close();
    }
}

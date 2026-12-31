package com.capgemini.training.strings.level2;

import java.util.Scanner;

/**
 * Trims leading and trailing spaces using charAt() and compares with String.trim().
 *
 * @author Anand
 * @since 31-12-2026
 */
public class CustomTrim {
    public static int[] findTrimBounds(String text) {
        int start = 0;
        int end = text.length() - 1;
        while (start <= end && text.charAt(start) == ' ') {
            start++;
        }
        while (end >= start && text.charAt(end) == ' ') {
            end--;
        }
        return new int[]{start, end + 1};
    }

    public static String customSubstring(String text, int start, int end) {
        StringBuilder result = new StringBuilder();
        for (int i = start; i < end; i++) {
            result.append(text.charAt(i));
        }
        return result.toString();
    }

    public static boolean compareStrings(String first, String second) {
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
        System.out.print("Enter text with leading/trailing spaces: ");
        String text = input.nextLine();

        int[] bounds = findTrimBounds(text);
        String customTrimmed = customSubstring(text, bounds[0], bounds[1]);
        String builtInTrimmed = text.trim();

        System.out.println("Custom trimmed: '" + customTrimmed + "'");
        System.out.println("Built-in trimmed: '" + builtInTrimmed + "'");
        System.out.println("Matches trim(): " + compareStrings(customTrimmed, builtInTrimmed));

        input.close();
    }
}

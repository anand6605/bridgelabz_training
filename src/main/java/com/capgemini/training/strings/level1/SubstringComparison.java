package com.capgemini.training.strings.level1;

import java.util.Scanner;

/**
 * Creates a substring using charAt() and compares it with String.substring().
 *
 * @author Anand
 * @since 31-12-2026
 */
public class SubstringComparison {
    public static String createSubstring(String text, int start, int end) {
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

        System.out.print("Enter text: ");
        String text = input.next();
        System.out.print("Enter start index: ");
        int start = input.nextInt();
        System.out.print("Enter end index: ");
        int end = input.nextInt();

        if (start < 0 || end > text.length() || start > end) {
            System.out.println("Invalid start/end indices.");
            input.close();
            return;
        }

        String customSub = createSubstring(text, start, end);
        String builtInSub = text.substring(start, end);

        System.out.println("Custom substring: " + customSub);
        System.out.println("Built-in substring: " + builtInSub);
        System.out.println("Strings are equal: " + compareStrings(customSub, builtInSub));

        input.close();
    }
}

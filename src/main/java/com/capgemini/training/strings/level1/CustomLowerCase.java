package com.capgemini.training.strings.level1;

import java.util.Scanner;

/**
 * Converts text to lowercase using ASCII arithmetic and compares with toLowerCase().
 *
 * @author Anand
 * @since 31-12-2026
 */
public class CustomLowerCase {
    public static String convertToLowerCase(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32);
            }
            result.append(ch);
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
        String text = input.nextLine();

        String customLower = convertToLowerCase(text);
        String builtInLower = text.toLowerCase();

        System.out.println("Custom lowercase: " + customLower);
        System.out.println("Built-in lowercase: " + builtInLower);
        System.out.println("Strings match: " + compareStrings(customLower, builtInLower));

        input.close();
    }
}

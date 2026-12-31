package com.capgemini.training.strings.level1;

import java.util.Scanner;

/**
 * Converts text to uppercase using ASCII arithmetic and compares with toUpperCase().
 *
 * @author Anand
 * @since 31-12-2026
 */
public class CustomUpperCase {
    public static String convertToUpperCase(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                ch = (char) (ch - 32);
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

        String customUpper = convertToUpperCase(text);
        String builtInUpper = text.toUpperCase();

        System.out.println("Custom uppercase: " + customUpper);
        System.out.println("Built-in uppercase: " + builtInUpper);
        System.out.println("Strings match: " + compareStrings(customUpper, builtInUpper));

        input.close();
    }
}

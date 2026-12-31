package com.capgemini.training.builtin_functions.functions;

import java.util.Scanner;

/**
 * Modular palindrome checker separating input, verification, and output functions.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class PalindromeChecker {
    public static String getInput(Scanner input) {
        System.out.print("Enter a string: ");
        return input.nextLine();
    }

    public static boolean isPalindrome(String text) {
        String cleaned = text.toLowerCase().replaceAll("[^a-z0-9]", "");
        int left = 0;
        int right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void displayResult(String text, boolean result) {
        System.out.println("\"" + text + "\" is palindrome: " + result);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String text = getInput(input);
        boolean result = isPalindrome(text);
        displayResult(text, result);

        input.close();
    }
}

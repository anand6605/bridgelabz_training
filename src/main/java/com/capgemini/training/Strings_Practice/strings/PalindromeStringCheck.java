package com.capgemini.training.builtin_functions.strings;

import java.util.Scanner;

/**
 * Checks if a given string is a palindrome.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class PalindromeStringCheck {
    public static boolean isPalindrome(String text) {
        String cleaned = text.toLowerCase().replaceAll("\\s+", "");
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

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = input.nextLine();

        System.out.println("Is palindrome: " + isPalindrome(text));

        input.close();
    }
}

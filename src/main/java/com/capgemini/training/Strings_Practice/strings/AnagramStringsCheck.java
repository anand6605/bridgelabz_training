package com.capgemini.training.builtin_functions.strings;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Checks if two strings are anagrams of each other.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class AnagramStringsCheck {
    public static boolean areAnagrams(String first, String second) {
        String s1 = first.toLowerCase().replaceAll("\\s+", "");
        String s2 = second.toLowerCase().replaceAll("\\s+", "");

        if (s1.length() != s2.length()) {
            return false;
        }
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String first = input.nextLine();
        System.out.print("Enter second string: ");
        String second = input.nextLine();

        System.out.println("Are anagrams: " + areAnagrams(first, second));

        input.close();
    }
}

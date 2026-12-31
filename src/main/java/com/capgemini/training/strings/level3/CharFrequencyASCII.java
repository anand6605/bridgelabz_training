package com.capgemini.training.strings.level3;

import java.util.Scanner;

/**
 * Finds character frequencies using a 256-entry ASCII array and returns a 2D String array.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class CharFrequencyASCII {
    public static String[][] findFrequencies(String text) {
        int[] freq = new int[256];
        for (int i = 0; i < text.length(); i++) {
            freq[text.charAt(i)]++;
        }

        int unique = 0;
        for (int f : freq) {
            if (f > 0) unique++;
        }

        String[][] result = new String[unique][2];
        int idx = 0;
        for (int i = 0; i < 256; i++) {
            if (freq[i] > 0) {
                result[idx][0] = String.valueOf((char) i);
                result[idx][1] = String.valueOf(freq[i]);
                idx++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = input.nextLine();

        String[][] result = findFrequencies(text);
        System.out.println("Char	Frequency");
        for (String[] row : result) {
            System.out.println(row[0] + "	" + row[1]);
        }

        input.close();
    }
}

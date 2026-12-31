package com.capgemini.training.builtin_functions.functions;

import java.util.Random;
import java.util.Scanner;

/**
 * Computer guesses a user's secret number between 1 and 100 based on high/low/correct feedback.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class NumberGuessingGame {
    public static int generateGuess(int low, int high, Random random) {
        return low + random.nextInt(high - low + 1);
    }

    public static String getFeedback(Scanner input, int guess) {
        System.out.print("Is your number " + guess + "? (high / low / correct): ");
        return input.next().trim().toLowerCase();
    }

    public static int[] updateBounds(int low, int high, int guess, String feedback) {
        if ("high".equals(feedback)) {
            high = guess - 1;
        } else if ("low".equals(feedback)) {
            low = guess + 1;
        }
        return new int[]{low, high};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        int low = 1;
        int high = 100;
        int attempts = 0;

        System.out.println("Think of a number between 1 and 100.");
        while (low <= high) {
            int guess = generateGuess(low, high, random);
            attempts++;
            String feedback = getFeedback(input, guess);

            if ("correct".equals(feedback)) {
                System.out.println("Guessed your number " + guess + " in " + attempts + " attempts!");
                break;
            }
            int[] bounds = updateBounds(low, high, guess, feedback);
            low = bounds[0];
            high = bounds[1];
        }

        input.close();
    }
}

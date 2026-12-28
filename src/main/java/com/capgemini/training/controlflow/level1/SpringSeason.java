package com.capgemini.training.controlflow.level1;

/**
 * Takes month and day as command-line arguments and checks if it is Spring Season (March 20 to June 20).
 *
 * @author Anand
 * @since 29-12-2026
 */
public class SpringSeason {
    public static void main(String[] args) {
        // Parse command-line arguments for month and day
        if (args.length < 2) {
            System.out.println("Please provide month and day as command-line arguments.");
            return;
        }
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Check if date falls between March 20 and June 20 inclusive
        boolean isSpring = (month == 3 && day >= 20 && day <= 31)
                || (month == 4 && day >= 1 && day <= 30)
                || (month == 5 && day >= 1 && day <= 31)
                || (month == 6 && day >= 1 && day <= 20);

        if (isSpring) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}

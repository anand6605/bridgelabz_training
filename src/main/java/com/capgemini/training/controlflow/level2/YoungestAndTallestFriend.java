package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Finds the youngest and tallest among Amar, Akbar, and Anthony.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class YoungestAndTallestFriend {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read ages
        System.out.print("Enter Amar's age: ");
        int amarAge = input.nextInt();
        System.out.print("Enter Akbar's age: ");
        int akbarAge = input.nextInt();
        System.out.print("Enter Anthony's age: ");
        int anthonyAge = input.nextInt();

        // Read heights
        System.out.print("Enter Amar's height (cm): ");
        double amarHeight = input.nextDouble();
        System.out.print("Enter Akbar's height (cm): ");
        double akbarHeight = input.nextDouble();
        System.out.print("Enter Anthony's height (cm): ");
        double anthonyHeight = input.nextDouble();

        // Determine youngest friend
        String youngest = "Amar";
        int minAge = amarAge;
        if (akbarAge < minAge) {
            minAge = akbarAge;
            youngest = "Akbar";
        }
        if (anthonyAge < minAge) {
            youngest = "Anthony";
        }

        // Determine tallest friend
        String tallest = "Amar";
        double maxHeight = amarHeight;
        if (akbarHeight > maxHeight) {
            maxHeight = akbarHeight;
            tallest = "Akbar";
        }
        if (anthonyHeight > maxHeight) {
            tallest = "Anthony";
        }

        System.out.println("The youngest friend is " + youngest);
        System.out.println("The tallest friend is " + tallest);

        input.close();
    }
}

package com.capgemini.training.builtin_functions.datetime;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Takes a date input, adds 7 days, 1 month, and 2 years, then subtracts 3 weeks.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class DateArithmetic {
    public static LocalDate calculateUpdatedDate(LocalDate inputDate) {
        return inputDate
                .plusDays(7)
                .plusMonths(1)
                .plusYears(2)
                .minusWeeks(3);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a date (yyyy-MM-dd): ");
        String dateText = input.next();

        try {
            LocalDate inputDate = LocalDate.parse(dateText);
            LocalDate updatedDate = calculateUpdatedDate(inputDate);

            System.out.println("Original Date: " + inputDate);
            System.out.println("Updated Date:  " + updatedDate);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use yyyy-MM-dd.");
        }

        input.close();
    }
}

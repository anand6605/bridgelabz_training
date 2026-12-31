package com.capgemini.training.builtin_functions.datetime;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Takes two date inputs and compares them using isBefore(), isAfter(), and isEqual().
 *
 * @author Anand
 * @since 31-12-2026
 */
public class DateComparison {
    public static void compareDates(LocalDate firstDate, LocalDate secondDate) {
        if (firstDate.isBefore(secondDate)) {
            System.out.println(firstDate + " is before " + secondDate);
        } else if (firstDate.isAfter(secondDate)) {
            System.out.println(firstDate + " is after " + secondDate);
        } else if (firstDate.isEqual(secondDate)) {
            System.out.println(firstDate + " is the same as " + secondDate);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter first date (yyyy-MM-dd): ");
            LocalDate firstDate = LocalDate.parse(input.next());

            System.out.print("Enter second date (yyyy-MM-dd): ");
            LocalDate secondDate = LocalDate.parse(input.next());

            compareDates(firstDate, secondDate);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use yyyy-MM-dd.");
        }

        input.close();
    }
}

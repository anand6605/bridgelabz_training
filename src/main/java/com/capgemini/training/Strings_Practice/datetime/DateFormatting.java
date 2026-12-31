package com.capgemini.training.builtin_functions.datetime;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Displays the current date in three different custom formats using DateTimeFormatter.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class DateFormatting {
    public static void displayFormattedDates(LocalDate date) {
        DateTimeFormatter format1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter format2 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter format3 = DateTimeFormatter.ofPattern("EEE, MMM dd, yyyy");

        System.out.println("Format 1 (dd/MM/yyyy):        " + date.format(format1));
        System.out.println("Format 2 (yyyy-MM-dd):        " + date.format(format2));
        System.out.println("Format 3 (EEE, MMM dd, yyyy): " + date.format(format3));
    }

    public static void main(String[] args) {
        LocalDate currentDate = LocalDate.now();
        displayFormattedDates(currentDate);
    }
}
